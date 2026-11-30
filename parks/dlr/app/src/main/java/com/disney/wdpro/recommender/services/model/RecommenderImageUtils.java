package com.disney.wdpro.recommender.services.model;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderImageUtils;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderImageUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String FOUR_X = "4x";

    @NotNull
    public static final String ONESIZE = "onesize";

    @NotNull
    public static final String ONE_POINT_FIVE_X = "1.5x";

    @NotNull
    public static final String ONE_X = "1x";

    @NotNull
    public static final String THREE_X = "3x";

    @NotNull
    public static final String TWO_X = "2x";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderImageUtils$Companion;", "", "<init>", "()V", "ONE_X", "", "ONE_POINT_FIVE_X", "TWO_X", "THREE_X", "FOUR_X", "ONESIZE", "getImageUrl", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "context", "Landroid/content/Context;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x004b  */
        @Nullable
        public final String getImageUrl(@Nullable Map<String, MediaFileData> image, @Nullable Context context) {
            String str;
            MediaFileData mediaFileData;
            Resources resources;
            DisplayMetrics displayMetrics;
            Float fValueOf = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Float.valueOf(displayMetrics.density);
            if (fValueOf != null) {
                double dFloatValue = fValueOf.floatValue();
                if (dFloatValue < 1.5d) {
                    str = RecommenderImageUtils.ONE_X;
                } else if (dFloatValue < 2.0d) {
                    str = RecommenderImageUtils.ONE_POINT_FIVE_X;
                } else if (dFloatValue < 3.0d) {
                    str = RecommenderImageUtils.TWO_X;
                } else if (dFloatValue < 4.0d) {
                    str = RecommenderImageUtils.THREE_X;
                } else if (dFloatValue >= 4.0d) {
                    str = RecommenderImageUtils.FOUR_X;
                } else {
                    str = RecommenderImageUtils.ONESIZE;
                }
            } else {
                str = RecommenderImageUtils.ONESIZE;
            }
            if (image == null) {
                return null;
            }
            if (image.containsKey(str)) {
                MediaFileData mediaFileData2 = image.get(str);
                if (mediaFileData2 != null) {
                    return mediaFileData2.getSrc();
                }
                return null;
            }
            if (!image.containsKey(RecommenderImageUtils.ONESIZE) || (mediaFileData = image.get(RecommenderImageUtils.ONESIZE)) == null) {
                return null;
            }
            return mediaFileData.getSrc();
        }

        private Companion() {
        }
    }
}
