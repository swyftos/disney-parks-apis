package p000;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςςςής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\"\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\b\u001a\u001a\u0010\t\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\b\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u000b¨\u0006\f"}, d2 = {"identityHexCode", "", "T", "instance", "(Ljava/lang/Object;)Ljava/lang/String;", "getInstanceLogger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "(Ljava/lang/Object;)Lorg/slf4j/Logger;", "getLogger", "hex32", "", "common-utils"}, k = 2, mv = {1, 1, 16})
public final class C0082 {
    /* JADX INFO: renamed from: Ѽ047C047CѼѼѼѼ, reason: contains not printable characters */
    public static final /* synthetic */ <T> Logger m618047C047C(T t) {
        StringBuilder sb = new StringBuilder();
        Intrinsics.reifiedOperationMarker(4, C0441.m1559040F040F040F("\u001a", (char) (C0420.m1522046D046D() ^ 831682914), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        return LoggerFactory.getLogger(sb.append(Object.class.getSimpleName()).append('-').append(m620047C047C(t)).toString());
    }

    /* JADX INFO: renamed from: Ѽ047CѼ047CѼѼѼ, reason: contains not printable characters */
    public static final String m619047C047C(int i) {
        String string = Long.toString(((long) i) & 4294967295L, CharsKt.checkRadix(16));
        Intrinsics.checkExpressionValueIsNotNull(string, C0441.m1557040F040F040F040F("ki\n{S\u0019\u0019-1~(R\\\\.{\u007fn\u0017 \u001e..yMLTi)(r\u0003\t\u000e!\u000f)3CY\u0014e_iy\u0010KR", (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0421.m1523046D046D046D046D() ^ (-2116079699)), (char) (C0420.m1522046D046D() ^ 831682823)));
        return StringsKt.padStart(string, 8, '0');
    }

    /* JADX INFO: renamed from: ѼѼ047C047CѼѼѼ, reason: contains not printable characters */
    public static final <T> String m620047C047C(T t) {
        return m619047C047C(System.identityHashCode(t));
    }

    /* JADX INFO: renamed from: ѼѼѼ047CѼѼѼ, reason: contains not printable characters */
    public static final /* synthetic */ <T> Logger m621047C(T t) {
        Intrinsics.reifiedOperationMarker(4, C0441.m1559040F040F040F("\u0014", (char) (C0420.m1522046D046D() ^ 831682879), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Logger logger = LoggerFactory.getLogger((Class<?>) Object.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        return logger;
    }
}
