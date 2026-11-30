package com.snap.camerakit;

import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/snap/camerakit/c;", "Ldk0/k;", "Lcom/snap/camerakit/c$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/c$a;)Ljava/io/Closeable;", "Lcom/snap/camerakit/c$a$b;", "requestUpdate", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/c$a$c;", "onResult", "", "waitFor", "(Lcom/snap/camerakit/c$a$b;Lcom/snap/camerakit/common/Consumer;)V", "observe", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface c extends k {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\n\f\rJ-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/snap/camerakit/c$a;", "", "Lcom/snap/camerakit/c$a$a;", "prompt", "Lcom/snap/camerakit/c$a$b;", "requestUpdate", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/c$a$c;", "onResult", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/c$a$a;Lcom/snap/camerakit/c$a$b;Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "b", "c", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.snap.camerakit.c$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/snap/camerakit/c$a$a;", "", "", "id", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Prompt {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final String message;

            public Prompt(String str, String str2) {
                this.id = str;
                this.message = str2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Prompt.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                Prompt prompt = (Prompt) other;
                return Objects.equals(this.id, prompt.id) && Objects.equals(this.message, prompt.message);
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.message.hashCode();
            }

            public String toString() {
                return "Prompt(id='" + this.id + "', message='" + this.message + "')";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/c$a$b;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER", "ALWAYS", "WHEN_DISMISSED_OR_MISSING", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum b {
            NEVER,
            ALWAYS,
            WHEN_DISMISSED_OR_MISSING
        }

        /* JADX INFO: renamed from: com.snap.camerakit.c$a$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/c$a$c;", "", "<init>", "()V", "a", "b", "c", "Lcom/snap/camerakit/c$a$c$a;", "Lcom/snap/camerakit/c$a$c$b;", "Lcom/snap/camerakit/c$a$c$c;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static abstract class AbstractC0018c {

            /* JADX INFO: renamed from: com.snap.camerakit.c$a$c$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/c$a$c$a;", "Lcom/snap/camerakit/c$a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0019a extends AbstractC0018c {
                public static final C0019a a = new C0019a();

                private C0019a() {
                    super(null);
                }

                public String toString() {
                    return "Accepted";
                }
            }

            /* JADX INFO: renamed from: com.snap.camerakit.c$a$c$b */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/c$a$c$b;", "Lcom/snap/camerakit/c$a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class b extends AbstractC0018c {
                public static final b a = new b();

                private b() {
                    super(null);
                }

                public String toString() {
                    return "Dismissed";
                }
            }

            /* JADX INFO: renamed from: com.snap.camerakit.c$a$c$c, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snap/camerakit/c$a$c$c;", "Lcom/snap/camerakit/c$a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class C0020c extends AbstractC0018c {
                public static final C0020c a = new C0020c();

                private C0020c() {
                    super(null);
                }

                public String toString() {
                    return "Missing";
                }
            }

            public /* synthetic */ AbstractC0018c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0018c() {
            }
        }

        Closeable a(Prompt prompt, b requestUpdate, Consumer<AbstractC0018c> onResult);
    }

    Closeable connectInput(a input);

    Closeable observe(Consumer<a.AbstractC0018c> onResult);

    void waitFor(a.b requestUpdate, Consumer<a.AbstractC0018c> onResult);
}
