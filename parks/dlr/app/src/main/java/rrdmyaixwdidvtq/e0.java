package rrdmyaixwdidvtq;

import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import java.util.UUID;
import jq0.f1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "<init>", "()V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e0 extends jq0.d<String> {

    @NotNull
    public static final a h;
    public static int i = 65;
    public static int j = 1;
    public static int k = 2;
    public static int l;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/ids/DrmIdProvider$Companion;", "", "<init>", "()V", "", "WIDEVINE_UUID", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        int i2 = i;
        if (((j + i2) * i2) % k != l) {
            if (((i() + i2) * i) % k != l) {
                i = 1;
                l = 74;
            }
            i = j();
            l = 63;
        }
        if (((i2 + j) * i) % k != l) {
            i = 33;
            l = j();
        }
        h = aVar;
    }

    public e0() {
        super(rrdmyaixwdidvtq.a.b.a.h(), null, 2, null);
    }

    public static int i() {
        return 1;
    }

    public static int j() {
        return 68;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        MediaDrm mediaDrm = new MediaDrm(UUID.fromString("EDEF8BA9-79D6-4ACE-A3C8-27DCD51D21ED"));
        try {
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            Intrinsics.checkNotNullExpressionValue(propertyByteArray, "mediaDrm.getPropertyByte…ROPERTY_DEVICE_UNIQUE_ID)");
            return f1.d(propertyByteArray);
        } catch (UnsupportedSchemeException e) {
            s0.a.o("DRM ID is not supported by this device: " + e.getMessage(), new Object[0]);
            return null;
        } finally {
            mediaDrm.close();
        }
    }
}
