package com.getkeepsafe.relinker.elf;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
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
