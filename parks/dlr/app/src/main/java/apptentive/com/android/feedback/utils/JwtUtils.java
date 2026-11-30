package apptentive.com.android.feedback.utils;

import android.util.Base64;
import eb.a;
import fb.d;
import fb.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/utils/JwtUtils;", "", "()V", "EXPECTED_JWT_PARTS", "", "JWT_PART_PAYLOAD", "extractSub", "", "Lapptentive/com/android/feedback/utils/JwtString;", "jwt", "JwtPayload", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JwtUtils {
    private static final int EXPECTED_JWT_PARTS = 3;

    @NotNull
    public static final JwtUtils INSTANCE = new JwtUtils();
    private static final int JWT_PART_PAYLOAD = 1;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/utils/JwtUtils$JwtPayload;", "", "sub", "", "(Ljava/lang/String;)V", "getSub", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class JwtPayload {

        @Nullable
        private final String sub;

        public JwtPayload(@Nullable String str) {
            this.sub = str;
        }

        public static /* synthetic */ JwtPayload copy$default(JwtPayload jwtPayload, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jwtPayload.sub;
            }
            return jwtPayload.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSub() {
            return this.sub;
        }

        @NotNull
        public final JwtPayload copy(@Nullable String sub) {
            return new JwtPayload(sub);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JwtPayload) && Intrinsics.areEqual(this.sub, ((JwtPayload) other).sub);
        }

        @Nullable
        public final String getSub() {
            return this.sub;
        }

        public int hashCode() {
            String str = this.sub;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "JwtPayload(sub=" + this.sub + ')';
        }
    }

    private JwtUtils() {
    }

    @Nullable
    public final String extractSub(@NotNull String jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        List listSplit$default = StringsKt.split$default(jwt, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 3) {
            d.n(g.a.c(), "Invalid JWT format: expected 3 parts, found " + listSplit$default.size());
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 8);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(parts[JWT_PART_PAYLOAD], Base64.URL_SAFE)");
            try {
                Object objA = a.a.a(new String(bArrDecode, Charsets.UTF_8), JwtPayload.class);
                if (objA != null) {
                    return ((JwtPayload) objA).getSub();
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.utils.JwtUtils.JwtPayload");
            } catch (Exception e) {
                d.n(g.a.c(), "Error parsing JWT payload: " + e.getMessage());
                return null;
            }
        } catch (IllegalArgumentException e2) {
            d.n(g.a.c(), "Invalid JWT payload: " + e2.getMessage());
            return null;
        }
    }
}
