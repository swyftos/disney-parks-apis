package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public abstract class ExtensionBlock implements Block {
    public static ExtensionBlock retrieve(GifReader gifReader) throws IOException {
        byte bPeek = gifReader.peek();
        if (bPeek == -7) {
            return new GraphicControlExtension();
        }
        if (bPeek == 1) {
            return new PlaintTextExtension();
        }
        if (bPeek == -2) {
            return new CommentExtension();
        }
        if (bPeek == -1) {
            return new ApplicationExtension();
        }
        throw new GifParser.FormatException();
    }
}
