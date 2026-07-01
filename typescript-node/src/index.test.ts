
import _ from "underscore";
import { createTileBag, findMatchingTiles, findValidWords, letters, myConst, wordScore } from ".";

describe("Pairing test", () => {
  it("runs", () => {
    expect(myConst).toBe(false);
  });

  it("calculates the correct score", () => {
    expect(wordScore("GUARDIAN")).toBe(10);
    expect(wordScore("GŰARDIAN")).toBe(9);
  })

  it("creates the correct frequency", () => {
    const tileBag = createTileBag();
    expect(findMatchingTiles(tileBag, "A")).toHaveLength(9);
    expect(findMatchingTiles(tileBag, "B")).toHaveLength(2);
    expect(findMatchingTiles(tileBag, "E")).toHaveLength(12);

  })

  it("finds valid words", () => {
    const playerRack = [letters.A, letters.B, letters.E, letters.C, letters.F, letters.G, letters.S];
    const wordList = ["SAFE", "FACE", "FARCE", "BASE"];
    const validWords = findValidWords(playerRack, wordList);
    expect(validWords).toContain("SAFE");
    expect(validWords).toContain("FACE");
    expect(validWords).not.toContain("FARCE");
    expect(validWords).toContain("BASE");

  })

});
