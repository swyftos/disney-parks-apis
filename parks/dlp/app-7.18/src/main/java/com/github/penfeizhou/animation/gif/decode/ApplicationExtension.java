package com.github.penfeizhou.animation.gif.decode;

import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.github.penfeizhou.animation.gif.io.GifReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class ApplicationExtension extends ExtensionBlock {
    public String identifier;
    public int loopCount = -1;

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public int size() {
        return 0;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public void receive(GifReader gifReader) throws IOException {
        byte bPeek = gifReader.peek();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bPeek; i++) {
            sb.append((char) gifReader.peek());
        }
        String string = sb.toString();
        this.identifier = string;
        if ("NETSCAPE2.0".equals(string)) {
            if ((gifReader.peek() & CBORConstants.BYTE_BREAK) == 3 && (gifReader.peek() & CBORConstants.BYTE_BREAK) == 1) {
                this.loopCount = gifReader.readUInt16();
            }
            while (!DataSubBlock.retrieve(gifReader).isTerminal()) {
            }
            return;
        }
        while (!DataSubBlock.retrieve(gifReader).isTerminal()) {
        }
    }
}
