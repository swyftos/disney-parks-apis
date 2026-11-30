package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππλλ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a/\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0000¢\u0006\u0002\u0010\n\u001a5\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u0002H\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH\u0000¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"getClearBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "getGreyBox", "getSerializable", "T", "key", "", "serializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "putSerializable", "", "value", "Lkotlinx/serialization/SerializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStorageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageContainer.kt\ncom/inmobile/sse/core/storage/StorageContainerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class C0513 {

    /* JADX INFO: renamed from: Ц0426Ц04260426Ц0426, reason: contains not printable characters */
    public static int f37480426042604260426 = 2;

    /* JADX INFO: renamed from: Ц0426ЦЦ0426Ц0426, reason: contains not printable characters */
    public static int f3749042604260426 = 61;

    /* JADX INFO: renamed from: ЦЦ042604260426Ц0426, reason: contains not printable characters */
    public static int f37500426042604260426 = 0;

    /* JADX INFO: renamed from: ЦЦ0426Ц0426Ц0426, reason: contains not printable characters */
    public static int f3751042604260426 = 1;

    /* JADX INFO: renamed from: Ц0426042604260426Ц0426, reason: contains not printable characters */
    public static int m1027404260426042604260426() {
        return 0;
    }

    /* JADX INFO: renamed from: Ц04260426Ц0426Ц0426, reason: contains not printable characters */
    public static int m102750426042604260426() {
        return 2;
    }

    /* JADX INFO: renamed from: ЦЦЦ04260426Ц0426, reason: contains not printable characters */
    public static int m10276042604260426() {
        return 27;
    }

    /* JADX INFO: renamed from: ЦЦЦЦЦ04260426, reason: contains not printable characters */
    public static int m1027704260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ѧ0467046704670467ѧ0467, reason: contains not printable characters */
    public static final <T> void m1027804670467046704670467(InterfaceC0541 interfaceC0541, String key, T t, SerializationStrategy<? super T> serializer) {
        Intrinsics.checkNotNullParameter(interfaceC0541, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        String strEncodeToString = Json.INSTANCE.encodeToString(serializer, t);
        int i = f3749042604260426;
        if (((f3751042604260426 + i) * i) % f37480426042604260426 != f37500426042604260426) {
            f3749042604260426 = m10276042604260426();
            f37500426042604260426 = 12;
        }
        if ((i * (m1027704260426() + i)) % f37480426042604260426 != 0) {
            f3749042604260426 = 62;
            f37500426042604260426 = 33;
        }
        interfaceC0541.mo10290046704670467(key, strEncodeToString);
    }

    /* JADX INFO: renamed from: ѧ0467ѧ04670467ѧ0467, reason: contains not printable characters */
    public static final InterfaceC0541 m102790467046704670467(C0536 c0536) {
        Intrinsics.checkNotNullParameter(c0536, "<this>");
        C0547 c0547 = new C0547(c0536, EnumC0512.f3743041C041C041C);
        int i = f3749042604260426;
        int i2 = f3751042604260426;
        if (((i + i2) * i) % f37480426042604260426 != f37500426042604260426) {
            f3749042604260426 = m10276042604260426();
            f37500426042604260426 = 65;
        }
        if ((i * (i2 + i)) % m102750426042604260426() != 0) {
            int i3 = f3749042604260426;
            if ((i3 * (f3751042604260426 + i3)) % f37480426042604260426 != 0) {
                f3749042604260426 = m10276042604260426();
                f3751042604260426 = 17;
            }
            f3749042604260426 = m10276042604260426();
            f3751042604260426 = m10276042604260426();
        }
        return c0547;
    }

    /* JADX INFO: renamed from: ѧѧ046704670467ѧ0467, reason: contains not printable characters */
    public static final <T> T m102800467046704670467(InterfaceC0541 interfaceC0541, String key, DeserializationStrategy<T> serializer) {
        Intrinsics.checkNotNullParameter(interfaceC0541, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        int i = f3749042604260426;
        if (((f3751042604260426 + i) * i) % m102750426042604260426() != f37500426042604260426) {
            f3749042604260426 = m10276042604260426();
            f37500426042604260426 = m10276042604260426();
        }
        String strMo1029204670467 = interfaceC0541.mo1029204670467(key);
        if (strMo1029204670467 == null) {
            return null;
        }
        T t = (T) Json.INSTANCE.decodeFromString(serializer, strMo1029204670467);
        int i2 = f3749042604260426;
        int i3 = f3751042604260426;
        int i4 = f37480426042604260426;
        if (((i2 + i3) * i2) % i4 != f37500426042604260426) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                f3749042604260426 = 11;
                f37500426042604260426 = 5;
            }
            f3749042604260426 = m10276042604260426();
            f37500426042604260426 = m10276042604260426();
        }
        return t;
    }

    /* JADX INFO: renamed from: ѧѧѧ04670467ѧ0467, reason: contains not printable characters */
    public static final InterfaceC0541 m10281046704670467(C0536 c0536) {
        Intrinsics.checkNotNullParameter(c0536, "<this>");
        C0516 c0516 = new C0516(c0536);
        int i = f3749042604260426;
        int i2 = f3751042604260426;
        int i3 = (i + i2) * i;
        int i4 = f37480426042604260426;
        if (i3 % i4 != f37500426042604260426) {
            f3749042604260426 = 83;
            f37500426042604260426 = 19;
        }
        int i5 = f3749042604260426;
        if (((i5 + i2) * i5) % i4 != 0) {
            f3749042604260426 = 41;
            f37500426042604260426 = 21;
        }
        if (((i5 + i2) * f3749042604260426) % i4 != m1027404260426042604260426()) {
            f3749042604260426 = m10276042604260426();
            f37500426042604260426 = m10276042604260426();
        }
        return c0516;
    }
}
