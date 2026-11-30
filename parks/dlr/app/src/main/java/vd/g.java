package vd;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001:\u0004\u001d!%\u001fB©\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b'\u0010$R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00104R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u00103\u001a\u0004\b*\u00104R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b+\u00105\u001a\u0004\b%\u00106R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b&\u00105\u001a\u0004\b(\u00106R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006¢\u0006\f\n\u0004\b.\u0010:\u001a\u0004\b\u001d\u0010;R#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020\u00168\u0006¢\u0006\f\n\u0004\b)\u0010:\u001a\u0004\b2\u0010;R\u0017\u0010\u001a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u00108\u001a\u0004\b0\u00109¨\u0006<"}, d2 = {"Lvd/g;", "", "", "content", "", "width", "maxWidth", "height", "verticalInset", "horizontalInset", "Lvd/g$b;", "verticalAlignment", "horizontalAlignment", "Lvd/g$c;", "displayAnimation", "dismissAnimation", "backdropColor", "", "backdropOpacity", "cornerRadius", "", "shouldTakeOverUi", "", "assetMap", "Lvd/g$d;", "gestureMap", "fitToContent", "<init>", "(Ljava/lang/String;IIIIILvd/g$b;Lvd/g$b;Lvd/g$c;Lvd/g$c;Ljava/lang/String;FFZLjava/util/Map;Ljava/util/Map;Z)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "I", "q", "()I", "c", "m", "j", "e", "p", "f", "l", "g", "Lvd/g$b;", "o", "()Lvd/g$b;", "h", "k", "i", "Lvd/g$c;", "()Lvd/g$c;", "F", "()F", "n", "Z", "()Z", "Ljava/util/Map;", "()Ljava/util/Map;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int maxWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int verticalInset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int horizontalInset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final b verticalAlignment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final b horizontalAlignment;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final c displayAnimation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final c dismissAnimation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final String backdropColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final float backdropOpacity;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final float cornerRadius;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final boolean shouldTakeOverUi;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> assetMap;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final Map<d, String> gestureMap;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final boolean fitToContent;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u000bJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u0007J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010%J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020(¢\u0006\u0004\b-\u0010+J!\u00100\u001a\u00020\u00002\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040.¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u00002\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040.¢\u0006\u0004\b3\u00101J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00107R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00108R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00108R\u0016\u0010\u000e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00108R\u0016\u0010\u0010\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00108R\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00108R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00109R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00109R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010:R\u0016\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00107R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010;R\u0016\u0010&\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010;R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010<R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010>R\"\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00040=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0016\u0010,\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010<¨\u0006A"}, d2 = {"Lvd/g$a;", "", "<init>", "()V", "", "content", "e", "(Ljava/lang/String;)Lvd/g$a;", "", "width", "r", "(I)Lvd/g$a;", "maxWidth", "m", "height", "j", "verticalInset", "q", "horizontalInset", "l", "Lvd/g$b;", "verticalAlignment", "p", "(Lvd/g$b;)Lvd/g$a;", "horizontalAlignment", "k", "Lvd/g$c;", "displayAnimation", "h", "(Lvd/g$c;)Lvd/g$a;", "dismissAnimation", "g", "backgroundColor", "c", "", "backdropOpacity", "b", "(F)Lvd/g$a;", "cornerRadius", "f", "", "shouldTakeOverUi", "o", "(Z)Lvd/g$a;", "fitToContent", "n", "", "assetMap", "a", "(Ljava/util/Map;)Lvd/g$a;", "gestureMap", "i", "Lvd/g;", "d", "()Lvd/g;", "Ljava/lang/String;", "I", "Lvd/g$b;", "Lvd/g$c;", "F", "Z", "", "Ljava/util/Map;", "Lvd/g$d;", "gestures", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nInAppMessageSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMessageSettings.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,264:1\n1#2:265\n*E\n"})
    public static final class a {

        @NotNull
        private static final C0103a r = new C0103a(null);
        public static final int s = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private String content = "";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int width = 100;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int maxWidth = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int height = 100;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int verticalInset;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int horizontalInset;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private b verticalAlignment;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private b horizontalAlignment;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        private c displayAnimation;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        private c dismissAnimation;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        private String backgroundColor;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private float backdropOpacity;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private float cornerRadius;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private boolean shouldTakeOverUi;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @NotNull
        private Map<String, String> assetMap;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @NotNull
        private Map<d, String> gestures;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private boolean fitToContent;

        /* JADX INFO: renamed from: vd.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lvd/g$a$a;", "", "<init>", "()V", "", "toClip", "", "allowNegative", "a", "(IZ)I", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        private static final class C0103a {
            public /* synthetic */ C0103a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ int b(C0103a c0103a, int i, boolean z, int i2, Object obj) {
                if ((i2 & 2) != 0) {
                    z = false;
                }
                return c0103a.a(i, z);
            }

            public final int a(int toClip, boolean allowNegative) {
                if (!allowNegative && toClip <= 0) {
                    return 0;
                }
                if (toClip <= -100) {
                    return -100;
                }
                if (toClip >= 100) {
                    return 100;
                }
                return toClip;
            }

            private C0103a() {
            }
        }

        public a() {
            b bVar = b.CENTER;
            this.verticalAlignment = bVar;
            this.horizontalAlignment = bVar;
            c cVar = c.NONE;
            this.displayAnimation = cVar;
            this.dismissAnimation = cVar;
            this.backgroundColor = "#000000";
            this.assetMap = new LinkedHashMap();
            this.gestures = new LinkedHashMap();
        }

        @NotNull
        public final a a(@NotNull Map<String, String> assetMap) {
            Intrinsics.checkNotNullParameter(assetMap, "assetMap");
            this.assetMap = MapsKt.toMutableMap(assetMap);
            return this;
        }

        @NotNull
        public final a b(float backdropOpacity) {
            this.backdropOpacity = backdropOpacity;
            return this;
        }

        @NotNull
        public final a c(@NotNull String backgroundColor) {
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            this.backgroundColor = backgroundColor;
            return this;
        }

        @NotNull
        public final g d() {
            return new g(this.content, this.width, this.maxWidth, this.height, this.verticalInset, this.horizontalInset, this.verticalAlignment, this.horizontalAlignment, this.displayAnimation, this.dismissAnimation, this.backgroundColor, this.backdropOpacity, this.cornerRadius, this.shouldTakeOverUi, this.assetMap, this.gestures, this.fitToContent, null);
        }

        @NotNull
        public final a e(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            return this;
        }

        @NotNull
        public final a f(float cornerRadius) {
            this.cornerRadius = cornerRadius;
            return this;
        }

        @NotNull
        public final a g(@NotNull c dismissAnimation) {
            Intrinsics.checkNotNullParameter(dismissAnimation, "dismissAnimation");
            this.dismissAnimation = dismissAnimation;
            return this;
        }

        @NotNull
        public final a h(@NotNull c displayAnimation) {
            Intrinsics.checkNotNullParameter(displayAnimation, "displayAnimation");
            this.displayAnimation = displayAnimation;
            return this;
        }

        @NotNull
        public final a i(@NotNull Map<String, String> gestureMap) {
            Intrinsics.checkNotNullParameter(gestureMap, "gestureMap");
            for (Map.Entry<String, String> entry : gestureMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                d dVarA = d.INSTANCE.a(key);
                if (dVarA != null) {
                    this.gestures.put(dVarA, value);
                }
            }
            return this;
        }

        @NotNull
        public final a j(int height) {
            this.height = C0103a.b(r, height, false, 2, null);
            return this;
        }

        @NotNull
        public final a k(@NotNull b horizontalAlignment) {
            Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
            this.horizontalAlignment = horizontalAlignment;
            return this;
        }

        @NotNull
        public final a l(int horizontalInset) {
            this.horizontalInset = r.a(horizontalInset, true);
            return this;
        }

        @NotNull
        public final a m(int maxWidth) {
            this.maxWidth = maxWidth;
            return this;
        }

        @NotNull
        public final a n(boolean fitToContent) {
            this.fitToContent = fitToContent;
            return this;
        }

        @NotNull
        public final a o(boolean shouldTakeOverUi) {
            this.shouldTakeOverUi = shouldTakeOverUi;
            return this;
        }

        @NotNull
        public final a p(@NotNull b verticalAlignment) {
            Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
            this.verticalAlignment = verticalAlignment;
            return this;
        }

        @NotNull
        public final a q(int verticalInset) {
            this.verticalInset = r.a(verticalInset, true);
            return this;
        }

        @NotNull
        public final a r(int width) {
            this.width = C0103a.b(r, width, false, 2, null);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lvd/g$b;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "LEFT", "RIGHT", "TOP", "BOTTOM", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum b {
        CENTER,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lvd/g$c;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "LEFT", "RIGHT", "TOP", "BOTTOM", "CENTER", "FADE", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum c {
        NONE,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        CENTER,
        FADE
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lvd/g$d;", "", "", "gestureName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "a", "SWIPE_UP", "SWIPE_DOWN", "SWIPE_LEFT", "SWIPE_RIGHT", "TAP_BACKGROUND", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nInAppMessageSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMessageSettings.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,264:1\n8811#2,2:265\n9071#2,4:267\n*S KotlinDebug\n*F\n+ 1 InAppMessageSettings.kt\ncom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture\n*L\n75#1:265,2\n75#1:267,4\n*E\n"})
    public enum d {
        SWIPE_UP("swipeUp"),
        SWIPE_DOWN("swipeDown"),
        SWIPE_LEFT("swipeLeft"),
        SWIPE_RIGHT("swipeRight"),
        TAP_BACKGROUND("tapBackground");


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final Map<String, d> gestureToEnumMap;

        @NotNull
        private final String gestureName;

        /* JADX INFO: renamed from: vd.g$d$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lvd/g$d$a;", "", "<init>", "()V", "", "gestureName", "Lvd/g$d;", "a", "(Ljava/lang/String;)Lvd/g$d;", "", "gestureToEnumMap", "Ljava/util/Map;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final d a(@NotNull String gestureName) {
                Intrinsics.checkNotNullParameter(gestureName, "gestureName");
                return (d) d.gestureToEnumMap.get(gestureName);
            }

            private Companion() {
            }
        }

        static {
            d[] dVarArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(dVarArrValues.length), 16));
            for (d dVar : dVarArrValues) {
                linkedHashMap.put(dVar.gestureName, dVar);
            }
            gestureToEnumMap = linkedHashMap;
        }

        d(String str) {
            this.gestureName = str;
        }
    }

    public /* synthetic */ g(String str, int i, int i2, int i3, int i4, int i5, b bVar, b bVar2, c cVar, c cVar2, String str2, float f, float f2, boolean z, Map map, Map map2, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, bVar, bVar2, cVar, cVar2, str2, f, f2, z, map, map2, z2);
    }

    @NotNull
    public final Map<String, String> a() {
        return this.assetMap;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackdropColor() {
        return this.backdropColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getBackdropOpacity() {
        return this.backdropOpacity;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final c getDismissAnimation() {
        return this.dismissAnimation;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final c getDisplayAnimation() {
        return this.displayAnimation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getFitToContent() {
        return this.fitToContent;
    }

    @NotNull
    public final Map<d, String> i() {
        return this.gestureMap;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final b getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getHorizontalInset() {
        return this.horizontalInset;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getShouldTakeOverUi() {
        return this.shouldTakeOverUi;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final b getVerticalAlignment() {
        return this.verticalAlignment;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getVerticalInset() {
        return this.verticalInset;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    private g(String str, int i, int i2, int i3, int i4, int i5, b bVar, b bVar2, c cVar, c cVar2, String str2, float f, float f2, boolean z, Map<String, String> map, Map<d, String> map2, boolean z2) {
        this.content = str;
        this.width = i;
        this.maxWidth = i2;
        this.height = i3;
        this.verticalInset = i4;
        this.horizontalInset = i5;
        this.verticalAlignment = bVar;
        this.horizontalAlignment = bVar2;
        this.displayAnimation = cVar;
        this.dismissAnimation = cVar2;
        this.backdropColor = str2;
        this.backdropOpacity = f;
        this.cornerRadius = f2;
        this.shouldTakeOverUi = z;
        this.assetMap = map;
        this.gestureMap = map2;
        this.fitToContent = z2;
    }
}
