package apptentive.com.android.feedback.messagecenter.view;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/GreetingData;", "", "greetingTitle", "", "greetingBody", "avatarBitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getAvatarBitmap", "()Landroid/graphics/Bitmap;", "getGreetingBody", "()Ljava/lang/String;", "getGreetingTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GreetingData {

    @Nullable
    private final Bitmap avatarBitmap;

    @NotNull
    private final String greetingBody;

    @NotNull
    private final String greetingTitle;

    public GreetingData(@NotNull String str, @NotNull String str2, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(str, "greetingTitle");
        Intrinsics.checkNotNullParameter(str2, "greetingBody");
        this.greetingTitle = str;
        this.greetingBody = str2;
        this.avatarBitmap = bitmap;
    }

    public static /* synthetic */ GreetingData copy$default(GreetingData greetingData, String str, String str2, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = greetingData.greetingTitle;
        }
        if ((i & 2) != 0) {
            str2 = greetingData.greetingBody;
        }
        if ((i & 4) != 0) {
            bitmap = greetingData.avatarBitmap;
        }
        return greetingData.copy(str, str2, bitmap);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGreetingTitle() {
        return this.greetingTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGreetingBody() {
        return this.greetingBody;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bitmap getAvatarBitmap() {
        return this.avatarBitmap;
    }

    @NotNull
    public final GreetingData copy(@NotNull String greetingTitle, @NotNull String greetingBody, @Nullable Bitmap avatarBitmap) {
        Intrinsics.checkNotNullParameter(greetingTitle, "greetingTitle");
        Intrinsics.checkNotNullParameter(greetingBody, "greetingBody");
        return new GreetingData(greetingTitle, greetingBody, avatarBitmap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GreetingData)) {
            return false;
        }
        GreetingData greetingData = (GreetingData) other;
        return Intrinsics.areEqual(this.greetingTitle, greetingData.greetingTitle) && Intrinsics.areEqual(this.greetingBody, greetingData.greetingBody) && Intrinsics.areEqual(this.avatarBitmap, greetingData.avatarBitmap);
    }

    @Nullable
    public final Bitmap getAvatarBitmap() {
        return this.avatarBitmap;
    }

    @NotNull
    public final String getGreetingBody() {
        return this.greetingBody;
    }

    @NotNull
    public final String getGreetingTitle() {
        return this.greetingTitle;
    }

    public int hashCode() {
        int iHashCode = ((this.greetingTitle.hashCode() * 31) + this.greetingBody.hashCode()) * 31;
        Bitmap bitmap = this.avatarBitmap;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    @NotNull
    public String toString() {
        return "GreetingData(greetingTitle=" + this.greetingTitle + ", greetingBody=" + this.greetingBody + ", avatarBitmap=" + this.avatarBitmap + ')';
    }
}
