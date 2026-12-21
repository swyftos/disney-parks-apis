package org.minidns.edns;

import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class EdnsOption {
    public final int optionCode;
    protected final byte[] optionData;
    public final int optionLength;
    private String terminalOutputCache;
    private String toStringCache;

    protected abstract CharSequence asTerminalOutputInternal();

    public abstract Edns.OptionCode getOptionCode();

    protected abstract CharSequence toStringInternal();

    protected EdnsOption(int i, byte[] bArr) {
        this.optionCode = i;
        this.optionLength = bArr.length;
        this.optionData = bArr;
    }

    protected EdnsOption(byte[] bArr) {
        this.optionCode = getOptionCode().asInt;
        this.optionLength = bArr.length;
        this.optionData = bArr;
    }

    public final void writeToDos(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.optionCode);
        dataOutputStream.writeShort(this.optionLength);
        dataOutputStream.write(this.optionData);
    }

    public final String toString() {
        if (this.toStringCache == null) {
            this.toStringCache = toStringInternal().toString();
        }
        return this.toStringCache;
    }

    public final String asTerminalOutput() {
        if (this.terminalOutputCache == null) {
            this.terminalOutputCache = asTerminalOutputInternal().toString();
        }
        return this.terminalOutputCache;
    }

    public static EdnsOption parse(int i, byte[] bArr) {
        if (AnonymousClass1.$SwitchMap$org$minidns$edns$Edns$OptionCode[Edns.OptionCode.from(i).ordinal()] == 1) {
            return new Nsid(bArr);
        }
        return new UnknownEdnsOption(i, bArr);
    }

    /* JADX INFO: renamed from: org.minidns.edns.EdnsOption$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$minidns$edns$Edns$OptionCode;

        static {
            int[] iArr = new int[Edns.OptionCode.values().length];
            $SwitchMap$org$minidns$edns$Edns$OptionCode = iArr;
            try {
                iArr[Edns.OptionCode.NSID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
