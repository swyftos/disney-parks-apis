package id;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lid/f;", "Lid/d;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "<set-?>", "F", "Ljava/lang/String;", "C", "()Ljava/lang/String;", "intentAction", "", "G", "I", "B", "()I", "D", "(I)V", "centerImageIndex", "H", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f extends d {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    private String intentAction;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private int centerImageIndex;

    /* JADX INFO: renamed from: id.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/f$a;", "", "<init>", "()V", "", "carouselLayoutType", "", "b", "(Ljava/lang/String;)I", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(String carouselLayoutType) {
            return Intrinsics.areEqual(carouselLayoutType, "filmstrip") ? 1 : 0;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.centerImageIndex = -1;
        Companion companion = INSTANCE;
        this.centerImageIndex = companion.b(getCarouselLayout());
        if (bVar instanceof jd.a) {
            jd.a aVar = (jd.a) bVar;
            if (aVar.getActionName() != null) {
                this.intentAction = aVar.getActionName();
                Integer numB = bVar.b("centerImageIndex");
                this.centerImageIndex = numB != null ? numB.intValue() : companion.b(getCarouselLayout());
            }
        }
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final int getCenterImageIndex() {
        return this.centerImageIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getIntentAction() {
        return this.intentAction;
    }

    public final void D(int i) {
        this.centerImageIndex = i;
    }
}
