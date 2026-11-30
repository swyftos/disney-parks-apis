package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.Reader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϐϐκϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0252 {

    /* JADX INFO: renamed from: ѹ0479ѹ0479ѹѹ0479, reason: contains not printable characters */
    private final OpeningTriggerAction f840047904790479;

    /* JADX INFO: renamed from: ѹѹ04790479ѹѹ0479, reason: contains not printable characters */
    private final Reader f841047904790479;

    /* JADX INFO: renamed from: ѹѹѹ0479ѹѹ0479, reason: contains not printable characters */
    private final EnumC0347 f84204790479;

    public C0252(EnumC0347 enumC0347, OpeningTriggerAction openingTriggerAction, Reader reader) {
        Intrinsics.checkParameterIsNotNull(enumC0347, C0441.m1559040F040F040F("1\u0013)7b\u001af_o&\u001fD\r\u001axmgd/\u001bW", (char) (C0419.m1520046D046D046D() ^ 402053532), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        Intrinsics.checkParameterIsNotNull(openingTriggerAction, C0441.m1559040F040F040F("-.>275", (char) (C0421.m1523046D046D046D046D() ^ (-2116079809)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1557040F040F040F040F("7)$&&2", (char) (C0418.m1516046D046D046D() ^ 1672317555), (char) (C0420.m1522046D046D() ^ 831682955), (char) (C0420.m1522046D046D() ^ 831682817)));
        this.f84204790479 = enumC0347;
        this.f840047904790479 = openingTriggerAction;
        this.f841047904790479 = reader;
    }

    /* JADX INFO: renamed from: Н041DНН041DН041D, reason: contains not printable characters */
    public static /* synthetic */ C0252 m1111041D041D041D(C0252 c0252, EnumC0347 enumC0347, OpeningTriggerAction openingTriggerAction, Reader reader, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC0347 = c0252.f84204790479;
        }
        if ((i & 2) != 0) {
            openingTriggerAction = c0252.f840047904790479;
        }
        if ((i & 4) != 0) {
            reader = c0252.f841047904790479;
        }
        return c0252.m1116041D041D041D(enumC0347, openingTriggerAction, reader);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0252)) {
            return false;
        }
        C0252 c0252 = (C0252) obj;
        return Intrinsics.areEqual(this.f84204790479, c0252.f84204790479) && Intrinsics.areEqual(this.f840047904790479, c0252.f840047904790479) && Intrinsics.areEqual(this.f841047904790479, c0252.f841047904790479);
    }

    public int hashCode() {
        EnumC0347 enumC0347 = this.f84204790479;
        int iHashCode = (enumC0347 != null ? enumC0347.hashCode() : 0) * 31;
        OpeningTriggerAction openingTriggerAction = this.f840047904790479;
        int iHashCode2 = (iHashCode + (openingTriggerAction != null ? openingTriggerAction.hashCode() : 0)) * 31;
        Reader reader = this.f841047904790479;
        return iHashCode2 + (reader != null ? reader.hashCode() : 0);
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("p\u0017\u001e\u0010\u001e\u001b\u000f\u001b~!\u0017!\u001d#\u001d\u000b*\"!\"!/~\"4*11k.4;-;8,8\u001c>4>:@:\u00158J@GG\u0017", (char) (C0420.m1522046D046D() ^ 831682856), (char) (C0419.m1520046D046D046D() ^ 402053412), (char) (C0418.m1516046D046D046D() ^ 1672317488))).append(this.f84204790479).append(C0441.m1559040F040F040F("|+\u001d<c\u001c\fHh", (char) (C0419.m1520046D046D046D() ^ 402053515), (char) (C0419.m1520046D046D046D() ^ 402053598))).append(this.f840047904790479).append(C0441.m1559040F040F040F("\u001f\u0014g[X\\^l8", (char) (C0420.m1522046D046D() ^ 831682981), (char) (C0420.m1522046D046D() ^ 831682825))).append(this.f841047904790479).append(C0441.m1559040F040F040F("\u000b", (char) (C0418.m1516046D046D046D() ^ 1672317626), (char) (C0420.m1522046D046D() ^ 831682819))).toString();
    }

    /* JADX INFO: renamed from: Н041D041D041DНН041D, reason: contains not printable characters */
    public final OpeningTriggerAction m1112041D041D041D041D() {
        return this.f840047904790479;
    }

    /* JADX INFO: renamed from: Н041D041DН041DН041D, reason: contains not printable characters */
    public final OpeningTriggerAction m1113041D041D041D041D() {
        return this.f840047904790479;
    }

    /* JADX INFO: renamed from: Н041DН041D041DН041D, reason: contains not printable characters */
    public final Reader m1114041D041D041D041D() {
        return this.f841047904790479;
    }

    /* JADX INFO: renamed from: НН041D041DНН041D, reason: contains not printable characters */
    public final EnumC0347 m1115041D041D041D() {
        return this.f84204790479;
    }

    /* JADX INFO: renamed from: НН041DН041DН041D, reason: contains not printable characters */
    public final C0252 m1116041D041D041D(EnumC0347 enumC0347, OpeningTriggerAction openingTriggerAction, Reader reader) {
        Intrinsics.checkParameterIsNotNull(enumC0347, C0441.m1557040F040F040F040F("\u001a '\u0019'$\u0018$\b* *&,&\u0001$6,33", (char) (C0418.m1516046D046D046D() ^ 1672317639), (char) (C0419.m1520046D046D046D() ^ 402053473), (char) (C0420.m1522046D046D() ^ 831682816)));
        Intrinsics.checkParameterIsNotNull(openingTriggerAction, C0441.m1557040F040F040F040F("'+6--.", (char) (C0421.m1523046D046D046D046D() ^ (-2116079716)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079708)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1559040F040F040F("I;688D", (char) (C0420.m1522046D046D() ^ 831682984), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        return new C0252(enumC0347, openingTriggerAction, reader);
    }

    /* JADX INFO: renamed from: ННН041D041DН041D, reason: contains not printable characters */
    public final EnumC0347 m1117041D041D041D() {
        return this.f84204790479;
    }

    /* JADX INFO: renamed from: НННН041DН041D, reason: contains not printable characters */
    public final Reader m1118041D041D() {
        return this.f841047904790479;
    }
}
