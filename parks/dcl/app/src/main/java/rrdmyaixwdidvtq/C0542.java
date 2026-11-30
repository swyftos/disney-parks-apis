package rrdmyaixwdidvtq;

import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλππλπ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "<init>", "()V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0542 extends AbstractC0306<String> {

    /* JADX INFO: renamed from: ББББ0411ББ, reason: contains not printable characters */
    public static final C0543 f38770411;

    /* JADX INFO: renamed from: Ъ042A042A042A042AЪ042A, reason: contains not printable characters */
    public static int f3878042A042A042A042A042A = 2;

    /* JADX INFO: renamed from: Ъ042AЪ042A042AЪ042A, reason: contains not printable characters */
    public static int f3879042A042A042A042A = 65;

    /* JADX INFO: renamed from: ЪЪ042A042A042AЪ042A, reason: contains not printable characters */
    public static int f3880042A042A042A042A = 1;

    /* JADX INFO: renamed from: ЪЪЪЪЪ042A042A, reason: contains not printable characters */
    public static int f3881042A042A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλππλπ$πλλππλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider$Companion;", "", "()V", "WIDEVINE_UUID", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0543 {
        private C0543() {
        }

        public /* synthetic */ C0543(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0543 c0543 = new C0543(null);
        int i = f3879042A042A042A042A;
        if (((f3880042A042A042A042A + i) * i) % f3878042A042A042A042A042A != f3881042A042A) {
            if (((m10438042A042A042A042A() + i) * f3879042A042A042A042A) % f3878042A042A042A042A042A != f3881042A042A) {
                f3879042A042A042A042A = 1;
                f3881042A042A = 74;
            }
            f3879042A042A042A042A = m10439042A042A042A();
            f3881042A042A = 63;
        }
        if (((i + f3880042A042A042A042A) * f3879042A042A042A042A) % f3878042A042A042A042A042A != f3881042A042A) {
            f3879042A042A042A042A = 33;
            f3881042A042A = m10439042A042A042A();
        }
        f38770411 = c0543;
    }

    public C0542() {
        super(C0291.C0293.f2743046304630463.m927904540454(), null, 2, null);
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪ042A042A, reason: contains not printable characters */
    public static int m10438042A042A042A042A() {
        return 1;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪЪ042A042A, reason: contains not printable characters */
    public static int m10439042A042A042A() {
        return 68;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super String> continuation) {
        MediaDrm mediaDrm = new MediaDrm(UUID.fromString("EDEF8BA9-79D6-4ACE-A3C8-27DCD51D21ED"));
        try {
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            Intrinsics.checkNotNullExpressionValue(propertyByteArray, "mediaDrm.getPropertyByte…ROPERTY_DEVICE_UNIQUE_ID)");
            return C0685.m11117043B043B043B043B(propertyByteArray);
        } catch (UnsupportedSchemeException e) {
            C0689.f4526043E043E.m11144047F("DRM ID is not supported by this device: " + e.getMessage(), new Object[0]);
            return null;
        } finally {
            mediaDrm.close();
        }
    }
}
