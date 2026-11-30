package com.snap.camerakit;

import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/h;", "Ldk0/k;", "Lcom/snap/camerakit/h$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/h$a;)Ljava/io/Closeable;", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface h extends k {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0006\bJ\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/snap/camerakit/h$a;", "", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/h$a$b;", "onUserAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "b", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.snap.camerakit.h$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/snap/camerakit/h$a$a;", "", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0035a {
        }

        /* JADX INFO: renamed from: com.snap.camerakit.h$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/snap/camerakit/h$a$b;", "", "", "displayName", "Ljava/util/Date;", "birthDate", "Lcom/snap/camerakit/h$a$a;", "bitmoji", "<init>", "(Ljava/lang/String;Ljava/util/Date;Lcom/snap/camerakit/h$a$a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "Lcom/snap/camerakit/h$a$a;", "()Lcom/snap/camerakit/h$a$a;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class User {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final String displayName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Date birthDate;

            public User() {
                this(null, null, null, 7, null);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Date getBirthDate() {
                return this.birthDate;
            }

            public final C0035a b() {
                return null;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getDisplayName() {
                return this.displayName;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!User.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                User user = (User) other;
                return Objects.equals(this.displayName, user.displayName) && Objects.equals(this.birthDate, user.birthDate);
            }

            public int hashCode() {
                String str = this.displayName;
                int iHashCode = (str != null ? str.hashCode() : 0) * 31;
                Date date = this.birthDate;
                return (iHashCode + (date != null ? date.hashCode() : 0)) * 31;
            }

            public String toString() {
                return "User(displayName=" + this.displayName + ", birthDate=" + this.birthDate + ", bitmoji=" + ((Object) null) + ')';
            }

            public User(String str, Date date, C0035a c0035a) {
                this.displayName = str;
                this.birthDate = date;
            }

            public /* synthetic */ User(String str, Date date, C0035a c0035a, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : c0035a);
            }
        }

        Closeable a(Consumer<User> onUserAvailable);
    }

    Closeable connectInput(a input);
}
