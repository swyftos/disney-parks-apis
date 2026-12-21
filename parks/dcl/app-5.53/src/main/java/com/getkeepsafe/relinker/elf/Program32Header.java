package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Program32Header extends Elf$ProgramHeader {
    public Program32Header(final ElfParser parser, final Elf$Header header, final long index) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j = header.phoff + (index * ((long) header.phentsize));
        this.type = parser.readWord(byteBufferAllocate, j);
        this.offset = parser.readWord(byteBufferAllocate, 4 + j);
        this.vaddr = parser.readWord(byteBufferAllocate, 8 + j);
        this.memsz = parser.readWord(byteBufferAllocate, j + 20);
    }
}
