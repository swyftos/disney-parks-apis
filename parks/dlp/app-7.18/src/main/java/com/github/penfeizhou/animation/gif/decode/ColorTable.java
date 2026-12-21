package com.github.penfeizhou.animation.gif.decode;

import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.github.penfeizhou.animation.gif.io.GifReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class ColorTable implements Block {
    private int[] colorTable;

    public ColorTable(int i) {
        this.colorTable = new int[i];
    }

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public void receive(GifReader gifReader) throws IOException {
        for (int i = 0; i < this.colorTable.length; i++) {
            byte bPeek = gifReader.peek();
            byte bPeek2 = gifReader.peek();
            byte bPeek3 = gifReader.peek();
            this.colorTable[i] = (bPeek & CBORConstants.BYTE_BREAK) | ((bPeek2 & CBORConstants.BYTE_BREAK) << 8) | ((bPeek3 & CBORConstants.BYTE_BREAK) << 16) | (-16777216);
        }
    }

    public int[] getColorTable() {
        return this.colorTable;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public int size() {
        return this.colorTable.length * 3;
    }
}
