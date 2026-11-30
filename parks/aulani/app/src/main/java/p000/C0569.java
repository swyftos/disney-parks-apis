package p000;

import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.hce.HceConnectionEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖχϖϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0569 {
    /* JADX INFO: renamed from: Њ040A040A040AЊ040AЊ, reason: contains not printable characters */
    public static final HceConnectionEvent m2194040A040A040A040A() {
        return new HceConnectionEvent(new C0580(), ReaderConnectionEventType.OPENED, -1, ReaderConnectionInfoType.INFO_NO_INFO);
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊ040AЊ, reason: contains not printable characters */
    public static final HceConnectionEvent m2195040A040A040A(int i) {
        return new HceConnectionEvent(new C0580(), ReaderConnectionEventType.CLOSED, i, ReaderConnectionInfoType.INFO_NO_INFO);
    }

    /* JADX INFO: renamed from: ЊЊ040A040AЊ040AЊ, reason: contains not printable characters */
    public static final HceConnectionEvent m2196040A040A040A(ReaderConnectionInfoType readerConnectionInfoType) {
        Intrinsics.checkParameterIsNotNull(readerConnectionInfoType, C0441.m1559040F040F040F("\u001e$\u001d'", (char) (C0418.m1516046D046D046D() ^ 1672317613), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        return new HceConnectionEvent(new C0580(), ReaderConnectionEventType.INFO, -1, readerConnectionInfoType);
    }
}
