package org.minidns.dnslabel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public abstract class NonLdhLabel extends DnsLabel {
    protected NonLdhLabel(String str) {
        super(str);
    }

    protected static DnsLabel fromInternal(String str) {
        if (UnderscoreLabel.isUnderscoreLabelInternal(str)) {
            return new UnderscoreLabel(str);
        }
        if (LeadingOrTrailingHyphenLabel.isLeadingOrTrailingHypenLabelInternal(str)) {
            return new LeadingOrTrailingHyphenLabel(str);
        }
        return new OtherNonLdhLabel(str);
    }
}
