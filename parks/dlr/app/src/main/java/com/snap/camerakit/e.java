package com.snap.camerakit;

import android.net.Uri;
import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/e;", "Ldk0/k;", "Lcom/snap/camerakit/e$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/e$a;)Ljava/io/Closeable;", "a", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface e extends k {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\b\nJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/e$a;", "", "Lcom/snap/camerakit/e$a$a;", "requirements", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/e$a$b;", "onResult", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/e$a$a;Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.snap.camerakit.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/e$a$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/snap/camerakit/e$a$a$b;", "Lcom/snap/camerakit/e$a$a$c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class AbstractC0022a {

            /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/e$a$a$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/snap/camerakit/e$a$a$a$a;", "Lcom/snap/camerakit/e$a$a$a$b;", "Lcom/snap/camerakit/e$a$a$a$c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static abstract class AbstractC0023a {

                /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$a, reason: collision with other inner class name */
                @Deprecated(message = "MediaProcessor enumerates all required media types explicitly, which makes this type redundant.")
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$a;", "Lcom/snap/camerakit/e$a$a$a;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static final class C0024a extends AbstractC0023a {
                    public static final C0024a a = new C0024a();

                    private C0024a() {
                        super(null);
                    }
                }

                /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$b */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$b;", "Lcom/snap/camerakit/e$a$a$a;", "<init>", "()V", "a", "b", "Lcom/snap/camerakit/e$a$a$a$b$a;", "Lcom/snap/camerakit/e$a$a$a$b$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static abstract class b extends AbstractC0023a {

                    /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$b$a, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$b$a;", "Lcom/snap/camerakit/e$a$a$a$b;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                    public static final class C0025a extends b {
                        public static final C0025a a = new C0025a();

                        private C0025a() {
                            super(null);
                        }
                    }

                    /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$b$b, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$b$b;", "Lcom/snap/camerakit/e$a$a$a$b;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                    public static final class C0026b extends b {
                        public static final C0026b a = new C0026b();

                        private C0026b() {
                            super(null);
                        }
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private b() {
                        super(null);
                    }
                }

                /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$c */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$c;", "Lcom/snap/camerakit/e$a$a$a;", "<init>", "()V", "a", "Lcom/snap/camerakit/e$a$a$a$c$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static abstract class c extends AbstractC0023a {

                    /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$a$c$a, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$a$a$a$c$a;", "Lcom/snap/camerakit/e$a$a$a$c;", "<init>", "()V", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                    public static final class C0027a extends c {
                        public static final C0027a a = new C0027a();

                        private C0027a() {
                            super(null);
                        }
                    }

                    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private c() {
                        super(null);
                    }
                }

                public /* synthetic */ AbstractC0023a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private AbstractC0023a() {
                }
            }

            /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$b */
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/snap/camerakit/e$a$a$b;", "Lcom/snap/camerakit/e$a$a;", "", "Lcom/snap/camerakit/e$a$a$a;", "mediaTypes", "<init>", "(Ljava/util/Set;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Lcom/snap/camerakit/e$a$a$a;", "getMediaType", "()Lcom/snap/camerakit/e$a$a$a;", "getMediaType$annotations", "()V", "mediaType", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class b extends AbstractC0022a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final Set<AbstractC0023a> mediaTypes;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private final AbstractC0023a mediaType;

                /* JADX WARN: Multi-variable type inference failed */
                public b(Set<? extends AbstractC0023a> set) {
                    super(null);
                    this.mediaTypes = set;
                    if (set.isEmpty()) {
                        throw new IllegalArgumentException("Media types cannot be empty.");
                    }
                    this.mediaType = (AbstractC0023a) set.iterator().next();
                }

                public final Set<AbstractC0023a> a() {
                    return this.mediaTypes;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return b.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.mediaTypes, ((b) other).mediaTypes);
                }

                public int hashCode() {
                    return this.mediaTypes.hashCode();
                }

                public String toString() {
                    return "Requirements.MultipleMediaItemsToPickFrom(mediaTypes=" + this.mediaTypes + ')';
                }
            }

            /* JADX INFO: renamed from: com.snap.camerakit.e$a$a$c */
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/snap/camerakit/e$a$a$c;", "Lcom/snap/camerakit/e$a$a;", "", "Lcom/snap/camerakit/e$a$a$a;", "mediaTypes", "<init>", "(Ljava/util/Set;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Lcom/snap/camerakit/e$a$a$a;", "getMediaType", "()Lcom/snap/camerakit/e$a$a$a;", "getMediaType$annotations", "()V", "mediaType", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class c extends AbstractC0022a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final Set<AbstractC0023a> mediaTypes;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private final AbstractC0023a mediaType;

                /* JADX WARN: Multi-variable type inference failed */
                public c(Set<? extends AbstractC0023a> set) {
                    super(null);
                    this.mediaTypes = set;
                    if (set.isEmpty()) {
                        throw new IllegalArgumentException("Media types cannot be empty.");
                    }
                    this.mediaType = (AbstractC0023a) set.iterator().next();
                }

                public final Set<AbstractC0023a> a() {
                    return this.mediaTypes;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return c.class.equals(other != null ? other.getClass() : null) && Objects.equals(this.mediaTypes, ((c) other).mediaTypes);
                }

                public int hashCode() {
                    return this.mediaTypes.hashCode();
                }

                public String toString() {
                    return "Requirements.SingleMediaItem(mediaTypes=" + this.mediaTypes + ')';
                }
            }

            public /* synthetic */ AbstractC0022a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0022a() {
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/e$a$b;", "", "<init>", "()V", "a", "b", "Lcom/snap/camerakit/e$a$b$a;", "Lcom/snap/camerakit/e$a$b$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class b {

            /* JADX INFO: renamed from: com.snap.camerakit.e$a$b$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/snap/camerakit/e$a$b$a;", "Lcom/snap/camerakit/e$a$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Lcom/snap/camerakit/e$b;", "a", "Ljava/util/List;", "()Ljava/util/List;", "items", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "requestMore", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0028a extends b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                private final List<b> items;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                private final Runnable requestMore;

                public final List<b> a() {
                    return this.items;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Runnable getRequestMore() {
                    return this.requestMore;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!C0028a.class.equals(other != null ? other.getClass() : null) || !Objects.equals(this.items, ((C0028a) other).items)) {
                        return false;
                    }
                    Runnable runnable = this.requestMore;
                    return Objects.equals(runnable, runnable);
                }

                public int hashCode() {
                    int iHashCode = this.items.hashCode() * 31;
                    Runnable runnable = this.requestMore;
                    return iHashCode + (runnable != null ? runnable.hashCode() : 0);
                }

                public String toString() {
                    return "Result.WithMediaItemsToPickFrom(items=" + this.items + ", requestMore=" + this.requestMore + ')';
                }
            }

            /* JADX INFO: renamed from: com.snap.camerakit.e$a$b$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/e$a$b$b;", "Lcom/snap/camerakit/e$a$b;", "Lcom/snap/camerakit/e$b;", "item", "Lcom/snap/camerakit/e$b;", "a", "()Lcom/snap/camerakit/e$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0029b extends b {
                public final b a() {
                    throw null;
                }
            }

            private b() {
            }
        }

        Closeable a(AbstractC0022a requirements, Consumer<b> onResult);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/e$b;", "", "<init>", "()V", "a", "b", "Lcom/snap/camerakit/e$b$a;", "Lcom/snap/camerakit/e$b$b;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/e$b$a;", "Lcom/snap/camerakit/e$b;", "a", "b", "c", "Lcom/snap/camerakit/e$b$a$b;", "Lcom/snap/camerakit/e$b$a$c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class a extends b {

            /* JADX INFO: renamed from: com.snap.camerakit.e$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/snap/camerakit/e$b$a$a;", "", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0030a {
            }

            /* JADX INFO: renamed from: com.snap.camerakit.e$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$b$a$b;", "Lcom/snap/camerakit/e$b$a;", "a", "Lcom/snap/camerakit/e$b$a$b$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static abstract class AbstractC0031b extends a {

                /* JADX INFO: renamed from: com.snap.camerakit.e$b$a$b$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0017\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/e$b$a$b$a;", "Lcom/snap/camerakit/e$b$a$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/net/Uri;", "a", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "uri", "b", "I", "d", "width", "height", "rotationDegrees", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static final class C0032a extends AbstractC0031b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final Uri uri;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                    private final int width;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                    private final int height;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                    private final int rotationDegrees;

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final int getHeight() {
                        return this.height;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final int getRotationDegrees() {
                        return this.rotationDegrees;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public final Uri getUri() {
                        return this.uri;
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public final int getWidth() {
                        return this.width;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!C0032a.class.equals(other != null ? other.getClass() : null)) {
                            return false;
                        }
                        C0032a c0032a = (C0032a) other;
                        return Objects.equals(this.uri, c0032a.uri) && this.width == c0032a.width && this.height == c0032a.height && this.rotationDegrees == c0032a.rotationDegrees;
                    }

                    public int hashCode() {
                        return (((((this.uri.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.rotationDegrees);
                    }

                    public String toString() {
                        return "Image.Original.ByUri(uri='" + this.uri + "', width=" + this.width + ", height=" + this.height + ", rotationDegrees=" + this.rotationDegrees + ')';
                    }
                }
            }

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/e$b$a$c;", "Lcom/snap/camerakit/e$b$a;", "Lcom/snap/camerakit/e$b$a$b;", "image", "Lcom/snap/camerakit/e$b$a$b;", "b", "()Lcom/snap/camerakit/e$b$a$b;", "Lcom/snap/camerakit/e$b$a$a;", "face", "Lcom/snap/camerakit/e$b$a$a;", "a", "()Lcom/snap/camerakit/e$b$a$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class c extends a {
                public final C0030a a() {
                    throw null;
                }

                public final AbstractC0031b b() {
                    throw null;
                }
            }
        }

        /* JADX INFO: renamed from: com.snap.camerakit.e$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$b$b;", "Lcom/snap/camerakit/e$b;", "a", "Lcom/snap/camerakit/e$b$b$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class AbstractC0033b extends b {

            /* JADX INFO: renamed from: com.snap.camerakit.e$b$b$a */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/snap/camerakit/e$b$b$a;", "Lcom/snap/camerakit/e$b$b;", "a", "Lcom/snap/camerakit/e$b$b$a$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static abstract class a extends AbstractC0033b {

                /* JADX INFO: renamed from: com.snap.camerakit.e$b$b$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/e$b$b$a$a;", "Lcom/snap/camerakit/e$b$b$a;", "Landroid/net/Uri;", "uri", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "", "durationInMillis", "J", "a", "()J", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                public static final class C0034a extends a {
                    public final long a() {
                        throw null;
                    }

                    public final Uri b() {
                        throw null;
                    }
                }
            }
        }

        private b() {
        }
    }

    Closeable connectInput(a input);
}
