package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers;

import org.jivesoftware.smack.packet.Stanza;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class AbstractPossibleJidTypeFilter extends AbstractJidTypeFilter {
    protected AbstractPossibleJidTypeFilter(AbstractJidTypeFilter.JidType jidType) {
        super(jidType);
    }

    public final boolean accept(Stanza stanza) {
        Jid jidToInspect = getJidToInspect(stanza);
        if (jidToInspect == null) {
            return false;
        }
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType[this.jidType.ordinal()];
        if (i == 1) {
            return jidToInspect.asEntityFullJidIfPossible() != null;
        }
        if (i == 2) {
            return jidToInspect.asEntityBareJidIfPossible() != null;
        }
        if (i == 3) {
            return jidToInspect.asDomainFullJidIfPossible() != null;
        }
        if (i == 4 || i == 5) {
            return true;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.AbstractPossibleJidTypeFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType;

        static {
            int[] iArr = new int[AbstractJidTypeFilter.JidType.values().length];
            $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType = iArr;
            try {
                iArr[AbstractJidTypeFilter.JidType.entityFull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType[AbstractJidTypeFilter.JidType.entityBare.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType[AbstractJidTypeFilter.JidType.domainFull.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType[AbstractJidTypeFilter.JidType.domainBare.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$chat$data$remote$smack$chat_markers$AbstractJidTypeFilter$JidType[AbstractJidTypeFilter.JidType.any.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
