<<<<<<< Updated upstream
import _ from "underscore";

export enum Colour {
    Black,
    White,
    Green,
    Yellow,
}
export class FruitMachine {
    slots: Colour[]
    constructor() { 
        this.slots = FruitMachine.spinFourSlots();
    }
    static spinOneSlot(): Colour {
        return _.sample([Colour.Black, Colour.White, Colour.Green, Colour.Yellow]) as Colour;
    }

    static spinFourSlots(): Colour[] {
        return Array(4).map(this.spinOneSlot);
    }

    static twoOrMoreSeq(slots: Colour[]): boolean {
        let twoOrMore = false;
        for (let i = 1; i < slots.length; i++) {
            const previousColour = slots[i - 1];
=======
import _ from 'underscore';

export enum Colour {
    Black, White, Green, Yellow
}
export class FruitMachine {
    static spinOneSlot = () => {
        return _.sample([Colour.Black, Colour.White, Colour.Green, Colour.Yellow])
    }

    static twoOrMoreSeq = (slots: Colour[]): boolean => {
        let twoOrMore = false;
        for (let i = 1; i < slots.length; i++) {
            const previousColour = slots[i-1];
>>>>>>> Stashed changes
            const currentColour = slots[i];
            if (previousColour == currentColour) {
                twoOrMore = true;
                break;
            }
        }
        return twoOrMore;
    }
}

const myConst = false;

export { myConst };
