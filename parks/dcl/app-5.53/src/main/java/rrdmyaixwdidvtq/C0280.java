package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππλλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a/\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0000¢\u0006\u0002\u0010\n\u001a5\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u0002H\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH\u0000¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"getClearBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "getGreyBox", "getSerializable", "T", "key", "", "serializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "putSerializable", "", "value", "Lkotlinx/serialization/SerializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nStorageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageContainer.kt\ncom/inmobile/sse/core/storage/StorageContainerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class C0280 {

    /* JADX INFO: renamed from: Ц0426Ц04260426Ц0426, reason: contains not printable characters */
    public static int f10850426042604260426 = 2;

    /* JADX INFO: renamed from: Ц0426ЦЦ0426Ц0426, reason: contains not printable characters */
    public static int f1086042604260426 = 61;

    /* JADX INFO: renamed from: ЦЦ042604260426Ц0426, reason: contains not printable characters */
    public static int f10870426042604260426 = 0;

    /* JADX INFO: renamed from: ЦЦ0426Ц0426Ц0426, reason: contains not printable characters */
    public static int f1088042604260426 = 1;

    /* JADX INFO: renamed from: Ц0426042604260426Ц0426, reason: contains not printable characters */
    public static int m294404260426042604260426() {
        return 0;
    }

    /* JADX INFO: renamed from: Ц04260426Ц0426Ц0426, reason: contains not printable characters */
    public static int m29450426042604260426() {
        return 2;
    }

    /* JADX INFO: renamed from: ЦЦЦ04260426Ц0426, reason: contains not printable characters */
    public static int m2946042604260426() {
        return 27;
    }

    /* JADX INFO: renamed from: ЦЦЦЦЦ04260426, reason: contains not printable characters */
    public static int m294704260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ѧ0467046704670467ѧ0467, reason: contains not printable characters */
    public static final <T> void m294804670467046704670467(InterfaceC0308 interfaceC0308, String str, T t, SerializationStrategy<? super T> serializationStrategy) {
        Intrinsics.checkNotNullParameter(interfaceC0308, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializer");
        String strEncodeToString = Json.Default.encodeToString(serializationStrategy, t);
        int i = f1086042604260426;
        if (((f1088042604260426 + i) * i) % f10850426042604260426 != f10870426042604260426) {
            f1086042604260426 = m2946042604260426();
            f10870426042604260426 = 12;
        }
        if ((i * (m294704260426() + i)) % f10850426042604260426 != 0) {
            f1086042604260426 = 62;
            f10870426042604260426 = 33;
        }
        interfaceC0308.mo2960046704670467(str, strEncodeToString);
    }

    /* JADX INFO: renamed from: ѧ0467ѧ04670467ѧ0467, reason: contains not printable characters */
    public static final InterfaceC0308 m29490467046704670467(C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0303, "<this>");
        C0314 c0314 = new C0314(c0303, EnumC0279.f1080041C041C041C);
        int i = f1086042604260426;
        int i2 = f1088042604260426;
        if (((i + i2) * i) % f10850426042604260426 != f10870426042604260426) {
            f1086042604260426 = m2946042604260426();
            f10870426042604260426 = 65;
        }
        if ((i * (i2 + i)) % m29450426042604260426() != 0) {
            int i3 = f1086042604260426;
            if ((i3 * (f1088042604260426 + i3)) % f10850426042604260426 != 0) {
                f1086042604260426 = m2946042604260426();
                f1088042604260426 = 17;
            }
            f1086042604260426 = m2946042604260426();
            f1088042604260426 = m2946042604260426();
        }
        return c0314;
    }

    /* JADX INFO: renamed from: ѧѧ046704670467ѧ0467, reason: contains not printable characters */
    public static final <T> T m29500467046704670467(InterfaceC0308 interfaceC0308, String str, DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(interfaceC0308, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(deserializationStrategy, "serializer");
        int i = f1086042604260426;
        if (((f1088042604260426 + i) * i) % m29450426042604260426() != f10870426042604260426) {
            f1086042604260426 = m2946042604260426();
            f10870426042604260426 = m2946042604260426();
        }
        String strMo296204670467 = interfaceC0308.mo296204670467(str);
        if (strMo296204670467 == null) {
            return null;
        }
        T t = (T) Json.Default.decodeFromString(deserializationStrategy, strMo296204670467);
        int i2 = f1086042604260426;
        int i3 = f1088042604260426;
        int i4 = f10850426042604260426;
        if (((i2 + i3) * i2) % i4 != f10870426042604260426) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                f1086042604260426 = 11;
                f10870426042604260426 = 5;
            }
            f1086042604260426 = m2946042604260426();
            f10870426042604260426 = m2946042604260426();
        }
        return t;
    }

    /* JADX INFO: renamed from: ѧѧѧ04670467ѧ0467, reason: contains not printable characters */
    public static final InterfaceC0308 m2951046704670467(C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0303, "<this>");
        C0283 c0283 = new C0283(c0303);
        int i = f1086042604260426;
        int i2 = f1088042604260426;
        int i3 = (i + i2) * i;
        int i4 = f10850426042604260426;
        if (i3 % i4 != f10870426042604260426) {
            f1086042604260426 = 83;
            f10870426042604260426 = 19;
        }
        int i5 = f1086042604260426;
        if (((i5 + i2) * i5) % i4 != 0) {
            f1086042604260426 = 41;
            f10870426042604260426 = 21;
        }
        if (((i5 + i2) * f1086042604260426) % i4 != m294404260426042604260426()) {
            f1086042604260426 = m2946042604260426();
            f10870426042604260426 = m2946042604260426();
        }
        return c0283;
    }
}
