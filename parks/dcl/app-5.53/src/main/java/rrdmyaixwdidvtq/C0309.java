package rrdmyaixwdidvtq;

import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλππλπ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "<init>", "()V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0309 extends AbstractC0073<String> {

    /* JADX INFO: renamed from: ББББ0411ББ, reason: contains not printable characters */
    public static final C0310 f12140411;

    /* JADX INFO: renamed from: Ъ042A042A042A042AЪ042A, reason: contains not printable characters */
    public static int f1215042A042A042A042A042A = 2;

    /* JADX INFO: renamed from: Ъ042AЪ042A042AЪ042A, reason: contains not printable characters */
    public static int f1216042A042A042A042A = 65;

    /* JADX INFO: renamed from: ЪЪ042A042A042AЪ042A, reason: contains not printable characters */
    public static int f1217042A042A042A042A = 1;

    /* JADX INFO: renamed from: ЪЪЪЪЪ042A042A, reason: contains not printable characters */
    public static int f1218042A042A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλππλπ$πλλππλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider$Companion;", "", "()V", "WIDEVINE_UUID", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0310 {
        private C0310() {
        }

        public /* synthetic */ C0310(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0310 c0310 = new C0310(null);
        int i = f1216042A042A042A042A;
        if (((f1217042A042A042A042A + i) * i) % f1215042A042A042A042A042A != f1218042A042A) {
            if (((m3108042A042A042A042A() + i) * f1216042A042A042A042A) % f1215042A042A042A042A042A != f1218042A042A) {
                f1216042A042A042A042A = 1;
                f1218042A042A = 74;
            }
            f1216042A042A042A042A = m3109042A042A042A();
            f1218042A042A = 63;
        }
        if (((i + f1217042A042A042A042A) * f1216042A042A042A042A) % f1215042A042A042A042A042A != f1218042A042A) {
            f1216042A042A042A042A = 33;
            f1218042A042A = m3109042A042A042A();
        }
        f12140411 = c0310;
    }

    public C0309() {
        super(C0058.C0060.f80046304630463.m194904540454(), null, 2, null);
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪ042A042A, reason: contains not printable characters */
    public static int m3108042A042A042A042A() {
        return 1;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪЪ042A042A, reason: contains not printable characters */
    public static int m3109042A042A042A() {
        return 68;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super String> continuation) {
        MediaDrm mediaDrm = new MediaDrm(UUID.fromString("EDEF8BA9-79D6-4ACE-A3C8-27DCD51D21ED"));
        try {
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            Intrinsics.checkNotNullExpressionValue(propertyByteArray, "mediaDrm.getPropertyByte…ROPERTY_DEVICE_UNIQUE_ID)");
            return C0452.m3787043B043B043B043B(propertyByteArray);
        } catch (UnsupportedSchemeException e) {
            C0456.f1863043E043E.m3814047F("DRM ID is not supported by this device: " + e.getMessage(), new Object[0]);
            return null;
        } finally {
            mediaDrm.close();
        }
    }
}
