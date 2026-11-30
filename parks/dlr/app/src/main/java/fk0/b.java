package fk0;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u0015J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJH\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JH\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\nH&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lfk0/b;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "facingFront", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$d;", "inputOptions", Utils.Str.EMPTY_STRING, "d", "(ZLjava/util/Set;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "succeeded", "callback", "b", "(ZLjava/util/Set;Lkotlin/jvm/functions/Function1;)V", "Lfk0/b$a;", "configuration", "c", "(Lfk0/b$a;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "a", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public interface b {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lfk0/b$a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "facingFront", "<init>", "(Z)V", "a", "Z", "()Z", "Lfk0/b$a$a;", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean facingFront;

        public /* synthetic */ a(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(z);
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean getFacingFront();

        private a(boolean z) {
            this.facingFront = z;
        }

        /* JADX INFO: renamed from: fk0.b$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, d2 = {"Lfk0/b$a$a;", "Lfk0/b$a;", Utils.Str.EMPTY_STRING, "facingFront", "Lfk0/c;", "aspectRatio", "Lfk0/e;", "crop", "<init>", "(ZLfk0/c;Lfk0/e;)V", Utils.Str.EMPTY_STRING, "toString", "()Ljava/lang/String;", Utils.Str.EMPTY_STRING, "hashCode", "()I", Utils.Str.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "a", "()Z", "c", "Lfk0/c;", "()Lfk0/c;", "d", "Lfk0/e;", "()Lfk0/e;", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final /* data */ class Default extends a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final boolean facingFront;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            private final c aspectRatio;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            private final e crop;

            public /* synthetic */ Default(boolean z, c cVar, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? c.RATIO_16_9 : cVar, (i & 4) != 0 ? e.b.a : eVar);
            }

            @Override // fk0.b.a
            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getFacingFront() {
                return this.facingFront;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final c getAspectRatio() {
                return this.aspectRatio;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final e getCrop() {
                return this.crop;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Default)) {
                    return false;
                }
                Default r5 = (Default) other;
                return getFacingFront() == r5.getFacingFront() && this.aspectRatio == r5.aspectRatio && Intrinsics.areEqual(this.crop, r5.crop);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v7 */
            public int hashCode() {
                boolean facingFront = getFacingFront();
                ?? r0 = facingFront;
                if (facingFront) {
                    r0 = 1;
                }
                return (((r0 * 31) + this.aspectRatio.hashCode()) * 31) + this.crop.hashCode();
            }

            @NotNull
            public String toString() {
                return "Default(facingFront=" + getFacingFront() + ", aspectRatio=" + this.aspectRatio + ", crop=" + this.crop + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Default(boolean z, @NotNull c aspectRatio, @NotNull e crop) {
                super(z, null);
                Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
                Intrinsics.checkNotNullParameter(crop, "crop");
                this.facingFront = z;
                this.aspectRatio = aspectRatio;
                this.crop = crop;
            }
        }
    }

    /* JADX INFO: renamed from: fk0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class C0023b {

        /* JADX INFO: renamed from: fk0.b$b$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "it", Utils.Str.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        static final class a extends Lambda implements Function1<Boolean, Unit> {
            public static final a l = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
            }
        }

        public static void a(@NotNull b bVar, boolean z) {
            bVar.d(z, SetsKt.emptySet());
        }

        public static void b(@NotNull b bVar, boolean z, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions) {
            Intrinsics.checkNotNullParameter(inputOptions, "inputOptions");
            bVar.b(z, inputOptions, a.l);
        }

        public static void c(@NotNull b bVar, boolean z, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions, @NotNull Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(inputOptions, "inputOptions");
            Intrinsics.checkNotNullParameter(callback, "callback");
            bVar.c(new a.Default(z, null, null, 6, null), inputOptions, callback);
        }
    }

    void b(boolean facingFront, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions, @NotNull Function1<? super Boolean, Unit> callback);

    void c(@NotNull a configuration, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions, @NotNull Function1<? super Boolean, Unit> callback);

    void d(boolean facingFront, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions);
}
