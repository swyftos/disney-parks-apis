package com.getkeepsafe.relinker.elf;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class Elf$Header {
    public boolean bigEndian;
    public int phentsize;
    public int phnum;
    public long phoff;
    public int shentsize;
    public int shnum;
    public long shoff;
    public int shstrndx;
    public int type;

    public abstract Elf$DynamicStructure getDynamicStructure(long baseOffset, int index) throws IOException;

    public abstract Elf$ProgramHeader getProgramHeader(long index) throws IOException;

    public abstract Elf$SectionHeader getSectionHeader(int index) throws IOException;
}
