package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class CommentExtension extends ExtensionBlock {
    private List dataSubBlocks = new ArrayList();

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public int size() {
        return 0;
    }

    @Override // com.github.penfeizhou.animation.gif.decode.Block
    public void receive(GifReader gifReader) throws IOException {
        while (true) {
            DataSubBlock dataSubBlockRetrieve = DataSubBlock.retrieve(gifReader);
            if (dataSubBlockRetrieve.isTerminal()) {
                return;
            } else {
                this.dataSubBlocks.add(dataSubBlockRetrieve);
            }
        }
    }
}
