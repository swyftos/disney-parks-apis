package org.minidns.edns;

import org.minidns.util.Hex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UnknownEdnsOption extends EdnsOption {
    protected UnknownEdnsOption(int i, byte[] bArr) {
        super(i, bArr);
    }

    @Override // org.minidns.edns.EdnsOption
    public Edns.OptionCode getOptionCode() {
        return Edns.OptionCode.UNKNOWN;
    }

    @Override // org.minidns.edns.EdnsOption
    protected CharSequence asTerminalOutputInternal() {
        return Hex.from(this.optionData);
    }

    @Override // org.minidns.edns.EdnsOption
    protected CharSequence toStringInternal() {
        return asTerminalOutputInternal();
    }
}
