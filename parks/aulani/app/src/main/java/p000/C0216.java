package p000;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.SeosResource;
import com.assaabloy.mobilekeys.api.SeosResourceException;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.StatusWord;
import java.util.Iterator;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδααδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0216 {
    /* JADX INFO: renamed from: ї0457їїї0457ї, reason: contains not printable characters */
    public static final C0226 m104704570457(MobileKeys mobileKeys, InterfaceC0181 interfaceC0181, EnumC0189 enumC0189) {
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F("opflrjSl\u0004|", (char) (C0418.m1516046D046D046D() ^ 1672317621), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(interfaceC0181, C0441.m1559040F040F040F("K<EH'8ED9><\u0016:19", (char) (C0420.m1522046D046D() ^ 831682983), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        Intrinsics.checkParameterIsNotNull(enumC0189, C0441.m1557040F040F040F040F("Xedenhd_^rhooEkestlt]\u0004{q", (char) (C0420.m1522046D046D() ^ 831682836), (char) (C0419.m1520046D046D046D() ^ 402053380), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        return new C0226(mobileKeys, interfaceC0181, enumC0189);
    }

    /* JADX INFO: renamed from: її0457її0457ї, reason: contains not printable characters */
    public static final boolean m104804570457(MobileKeys mobileKeys, InterfaceC0181 interfaceC0181, SeosResource seosResource, EnumC0189 enumC0189) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F("JK=CE=\";NG", (char) (C0418.m1516046D046D046D() ^ 1672317541), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        Intrinsics.checkParameterIsNotNull(interfaceC0181, C0441.m1559040F040F040F("\u001b\f\u0015\u0018v\b\u0015\u0014\t\u000e\fe\n\u0001\t", (char) (C0420.m1522046D046D() ^ 831682904), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        Intrinsics.checkParameterIsNotNull(seosResource, C0441.m1559040F040F040F("_RY^BVa^YWEH", (char) (C0418.m1516046D046D046D() ^ 1672317662), (char) (C0420.m1522046D046D() ^ 831682817)));
        Intrinsics.checkParameterIsNotNull(enumC0189, C0441.m1559040F040F040F("\n\u0015\u0016\u0015\u0018\u0010\u000e\u0007\u0010\"\u001a\u001f\u0019l\u0015\r%$\u001e$\u0007+%\u0019", (char) (C0418.m1516046D046D046D() ^ 1672317585), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        C0086 c0086 = new C0086();
        try {
            c0086.m635047C047C(seosResource);
            C0226 c0226 = (C0226) c0086.m635047C047C(m104704570457(mobileKeys, interfaceC0181, enumC0189));
            try {
                seosResource.open();
                Iterator it = SequencesKt.generateSequence(new C0207(seosResource)).iterator();
                while (it.hasNext()) {
                    seosResource.write(c0226.process((ApduCommand) it.next()));
                }
                z = true;
            } catch (SeosResourceException unused) {
                interfaceC0181.mo943045704570457();
                StatusWord statusWord = StatusWord.UNKNOWN;
                Intrinsics.checkExpressionValueIsNotNull(statusWord, C0441.m1557040F040F040F040F("7\u001bL\"o0XrBv\u0005n45z@\u0013N", (char) (C0418.m1516046D046D046D() ^ 1672317527), (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
                Object objMo94804570457 = interfaceC0181.mo94804570457(statusWord);
                if (objMo94804570457 != null) {
                    interfaceC0181.mo94704570457().m2272040A040A040A(objMo94804570457);
                }
                z = false;
            }
            CloseableKt.closeFinally(c0086, (Throwable) null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(c0086, th);
                throw th2;
            }
        }
    }
}
