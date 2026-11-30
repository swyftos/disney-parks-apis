package l3;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "high", "low", "", "b", "(CC)Z", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(char c7, char c8) {
        return Character.isHighSurrogate(c7) && Character.isLowSurrogate(c8);
    }
}
