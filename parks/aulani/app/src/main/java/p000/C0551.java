package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχχχϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0551 implements InterfaceC0255 {

    /* JADX INFO: renamed from: п043Fпппп043F, reason: contains not printable characters */
    private final Logger f2594043F043F;

    /* JADX INFO: renamed from: пп043Fппп043F, reason: contains not printable characters */
    private final InterfaceC0583 f2595043F043F;

    public C0551(InterfaceC0583 interfaceC0583) {
        Intrinsics.checkParameterIsNotNull(interfaceC0583, C0441.m1559040F040F040F("]]qc`aGc]`Xd", (char) (C0418.m1516046D046D046D() ^ 1672317618), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        this.f2595043F043F = interfaceC0583;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0551.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2594043F043F = logger;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws ApiException {
        if (this.f2595043F043F.mo2224044504450445() == null || this.f2595043F043F.mo2231044504450445()) {
            throw new ApiException(InternalErrorCode.ENDPOINT_ERROR);
        }
        return InterfaceC0255.EnumC0256.f855043B043B;
    }
}
