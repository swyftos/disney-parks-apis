package org.picocontainer.containers;

import java.io.IOException;
import java.io.StringReader;
import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
@Deprecated
public final class CommandLineArgumentsPicoContainer extends CommandLinePicoContainer {
    public CommandLineArgumentsPicoContainer(String str, String[] strArr) {
        super(str, strArr);
    }

    public CommandLineArgumentsPicoContainer(String str, String[] strArr, PicoContainer picoContainer) {
        super(str, strArr, picoContainer);
    }

    public CommandLineArgumentsPicoContainer(String str, StringReader stringReader) throws IOException {
        super(str, stringReader);
    }

    public CommandLineArgumentsPicoContainer(String str, StringReader stringReader, String[] strArr) throws IOException {
        super(str, stringReader, strArr);
    }

    public CommandLineArgumentsPicoContainer(String str, StringReader stringReader, String[] strArr, PicoContainer picoContainer) throws IOException {
        super(str, stringReader, strArr, picoContainer);
    }

    public CommandLineArgumentsPicoContainer(String[] strArr) {
        super(strArr);
    }

    public CommandLineArgumentsPicoContainer(String[] strArr, PicoContainer picoContainer) {
        super(strArr, picoContainer);
    }
}
