import _ from "underscore";

export type LetterTile = {
    letter: string;
    score: number;
    frequency: number;
};

export const letters: { [key: string]: LetterTile } = {
    A: { letter: "A", score: 1, frequency: 9 },
    B: { letter: "B", score: 3, frequency: 2 },
    C: { letter: "C", score: 3, frequency: 2 },
    D: { letter: "D", score: 2, frequency: 4 },
    E: { letter: "E", score: 1, frequency: 12 },
    F: { letter: "F", score: 4, frequency: 2 },
    G: { letter: "G", score: 2, frequency: 3 },
    H: { letter: "H", score: 4, frequency: 2 },
    I: { letter: "I", score: 1, frequency: 9 },
    J: { letter: "J", score: 8, frequency: 1 },
    K: { letter: "K", score: 5, frequency: 1 },
    L: { letter: "L", score: 1, frequency: 4 },
    M: { letter: "M", score: 3, frequency: 2 },
    N: { letter: "N", score: 1, frequency: 6 },
    O: { letter: "O", score: 1, frequency: 8 },
    P: { letter: "P", score: 3, frequency: 2 },
    Q: { letter: "Q", score: 10, frequency: 1 },
    R: { letter: "R", score: 1, frequency: 6 },
    S: { letter: "S", score: 1, frequency: 4 },
    T: { letter: "T", score: 1, frequency: 6 },
    U: { letter: "U", score: 1, frequency: 4 },
    V: { letter: "V", score: 4, frequency: 2 },
    W: { letter: "W", score: 4, frequency: 2 },
    X: { letter: "X", score: 8, frequency: 1 },
    Y: { letter: "Y", score: 4, frequency: 2 },
    Z: { letter: "Z", score: 10, frequency: 1 },
};

export const wordScore = (word: String): number => {
    const uppercaseWord = word.toUpperCase();
    return uppercaseWord.split("").reduce((acc, letter) => {
        if (letter in letters) {
            const letterScore = letters[letter as keyof typeof letters].score;
            acc += letterScore;
        }

        return acc;
    }, 0);
};

export const createTileBag = (): LetterTile[] => {
    const lettersArray = Object.values(letters);
    return lettersArray.reduce((acc, letterTile) => {
        const letterFrequency = letterTile.frequency;
        _.range(letterFrequency).forEach(() => {
            acc.push(letterTile);
        });
        return acc;
    }, [] as LetterTile[]);
};

export const findMatchingTiles = (tileBag: LetterTile[], letter: String) =>
    _.filter(tileBag, (tile) => {
        return tile.letter == letter;
    });

export const assignTilesDistribution = (tileBag: LetterTile[]) => {
    return _.sample(tileBag, 7);
};

export const playerRackString = (playerRack: LetterTile[]): string => {
    return playerRack.map((tile) => tile.letter.toString()).join("");
};

export const findValidWords = (
    playerRack: LetterTile[],
    wordList: string[],
) => {
    return wordList.reduce((acc, word) => {
        //console.log(`current word: ${word}`);
        let validWord = true;
        let wordLetters = word.split("");
        let remainingPlayerLetters = [...playerRack];
        let remainingWordLetters = wordLetters;
        while (
            remainingPlayerLetters.length > 0 &&
            remainingWordLetters.length > 0 &&
            validWord
        ) {
            //console.log(`remaining player letters: ${playerRackString(remainingPlayerLetters)}`)
            const wordLetter = remainingWordLetters.shift();
            //console.log(`checking ${wordLetter} in ${word}`);
            let rackLetterIndex = _.findIndex(
                playerRack,
                (tile) => tile.letter == wordLetter,
            );
            //console.log(`rackLetterIndex of ${wordLetter}: ${rackLetterIndex}`)
            if (rackLetterIndex >= 0) {
                remainingPlayerLetters.splice(rackLetterIndex, 1);
            } else {
                validWord = false;
            }
        }
        if (validWord) {
            //console.log(`valid word: ${word}`);
            acc.push(word);
        }
        return acc;
    }, [] as String[]);
};
const myConst = false;

export { myConst };
