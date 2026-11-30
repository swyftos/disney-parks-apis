package rrdmyaixwdidvtq;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλλππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/core/ids/AFATokenProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/core/InMobileService;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", Bookmarks.ELEMENT, "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "generateAFAToken", "()Ljava/lang/String;", "getAFAToken", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFATokenProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFATokenProvider.kt\ncom/inmobile/sse/core/ids/AFATokenProvider\n+ 2 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImplKt\n*L\n1#1,35:1\n170#2,7:36\n*S KotlinDebug\n*F\n+ 1 AFATokenProvider.kt\ncom/inmobile/sse/core/ids/AFATokenProvider\n*L\n22#1:36,7\n*E\n"})
public final class C0548 extends AbstractC0306<String> implements InterfaceC0578 {

    /* JADX INFO: renamed from: Ъ042A042AЪЪ042AЪ, reason: contains not printable characters */
    public static int f3912042A042A042A = 0;

    /* JADX INFO: renamed from: Ъ042AЪ042AЪ042AЪ, reason: contains not printable characters */
    public static int f3913042A042A042A = 2;

    /* JADX INFO: renamed from: ЪЪ042AЪЪ042AЪ, reason: contains not printable characters */
    public static int f3914042A042A = 37;

    /* JADX INFO: renamed from: ЪЪЪ042AЪ042AЪ, reason: contains not printable characters */
    public static int f3915042A042A = 1;

    /* JADX INFO: renamed from: Ы042B042BЫ042B042B042B, reason: contains not printable characters */
    private static final C0549 f3916042B042B042B042B042B = new C0549(null);

    /* JADX INFO: renamed from: ЫЫЫ042B042B042B042B, reason: contains not printable characters */
    private final C0536 f3917042B042B042B042B;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλλππ$πλπλλππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/core/ids/AFATokenProvider$Companion;", "", "()V", "storageKey_AFAToken", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class C0549 {
        private C0549() {
        }

        public /* synthetic */ C0549(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f3914042A042A;
        if ((i * (f3915042A042A + i)) % m10458042A042A042A042A() != 0) {
            f3914042A042A = 42;
            f3912042A042A042A = 52;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0548(C0536 storage) {
        super(C0291.C0293.f2743046304630463.m927504540454045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f3917042B042B042B042B = storage;
    }

    /* JADX INFO: renamed from: Ъ042A042A042AЪ042AЪ, reason: contains not printable characters */
    public static int m10458042A042A042A042A() {
        return 2;
    }

    /* JADX INFO: renamed from: ЪЪ042A042AЪ042AЪ, reason: contains not printable characters */
    public static int m10459042A042A042A() {
        return 42;
    }

    /* JADX INFO: renamed from: ЪЪЪЪ042A042AЪ, reason: contains not printable characters */
    public static int m10460042A042A() {
        return 1;
    }

    /* JADX INFO: renamed from: ѤѤ046404640464ѤѤ, reason: contains not printable characters */
    private final String m10461046404640464() {
        C0536 c0536 = this.f3917042B042B042B042B;
        EnumC0512 enumC0512 = EnumC0512.f3745041C041C;
        int i = f3914042A042A;
        int i2 = f3915042A042A;
        int i3 = i + i2;
        if (((i2 + i) * i) % f3913042A042A042A != f3912042A042A042A) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = m10459042A042A042A();
        }
        if ((i * i3) % m10458042A042A042A042A() != 0) {
            f3914042A042A = 53;
            f3912042A042A042A = 90;
        }
        return C0536.m103870467046704670467(c0536, enumC0512, "5230360F-22E4-46B8-AA27-DB912BB29E9F", null, 4, null);
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super String> continuation) {
        String strM10461046404640464 = m10461046404640464();
        int i = f3914042A042A;
        if (((m10460042A042A() + i) * i) % f3913042A042A042A != 0) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = 19;
        }
        int i2 = f3915042A042A;
        int i3 = f3914042A042A;
        if ((i3 * (m10460042A042A() + i3)) % f3913042A042A042A != 0) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = m10459042A042A042A();
        }
        if (((i + i2) * f3914042A042A) % f3913042A042A042A != f3912042A042A042A) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = m10459042A042A042A();
        }
        return strM10461046404640464;
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ04640464ѤѤ, reason: contains not printable characters */
    public final String m10462046404640464() {
        C0536 c0536 = this.f3917042B042B042B042B;
        EnumC0512 enumC0512 = EnumC0512.f3745041C041C;
        String strM103870467046704670467 = C0536.m103870467046704670467(c0536, enumC0512, "5230360F-22E4-46B8-AA27-DB912BB29E9F", null, 4, null);
        if (strM103870467046704670467 == null) {
            strM103870467046704670467 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strM103870467046704670467, "randomUUID().toString()");
            c0536.m1040804670467(enumC0512, "5230360F-22E4-46B8-AA27-DB912BB29E9F", strM103870467046704670467);
        }
        int i = f3914042A042A;
        if ((i * (f3915042A042A + i)) % f3913042A042A042A != 0) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = 22;
        }
        int i2 = f3914042A042A;
        if ((i2 * (f3915042A042A + i2)) % f3913042A042A042A != 0) {
            f3914042A042A = m10459042A042A042A();
            f3912042A042A042A = m10459042A042A042A();
        }
        return strM103870467046704670467;
    }
}
