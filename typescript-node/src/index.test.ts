import { assert } from "console";
import { Colour, FruitMachine, myConst } from ".";

describe("Pairing test", () => {
  it("runs", () => {
    expect(myConst).toBe(false);
  });

  it("two or more should be false if there are none adjacent", () => {
    const nonAdjacent = [
      Colour.Black,
      Colour.Green,
      Colour.Black,
      Colour.Green,
    ];
    assert(FruitMachine.twoOrMoreSeq(nonAdjacent) == false);
  });
});
