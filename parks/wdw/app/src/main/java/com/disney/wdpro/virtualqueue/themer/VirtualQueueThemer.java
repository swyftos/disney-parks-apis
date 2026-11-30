package com.disney.wdpro.virtualqueue.themer;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.j;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.VirtualQueueDocument;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ConflictData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.FilterData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ImageUrlData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.PositionData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ProgressData;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.flac.FlacConstants;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTableDecoder;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.b;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\b\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020)2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+J=\u0010'\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010,2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010.J'\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f2\u0006\u0010%\u001a\u00020/2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000e2\u0006\u0010%\u001a\u0002022\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b3\u00104J\u0017\u00103\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b3\u00107J\u001f\u0010:\u001a\u0002092\u0006\u0010%\u001a\u0002082\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020=2\u0006\u0010%\u001a\u00020<2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020=2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bD\u0010\u001eJ\u001f\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bG\u0010HJ\u001d\u0010K\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ/\u0010O\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020I2\u0006\u0010M\u001a\u00020\u000e2\b\b\u0002\u0010N\u001a\u00020\u0013¢\u0006\u0004\bO\u0010PJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u001f¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bT\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010YR\"\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010\u0017\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0017\u0010]\u001a\u0004\b\u0019\u0010^R\u0016\u0010_\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "virtualQueueRepository", "Lcom/disney/wdpro/dash/couchbase/j;", "cbEnvironment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;Lcom/disney/wdpro/dash/couchbase/j;Lcom/disney/wdpro/commons/i18n/a;Landroid/content/Context;)V", "", VirtualQueueConstants.CONTENT_ID, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", "getQueueDocument", "(Ljava/lang/String;)Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", "", "loadDocument", "(Ljava/lang/String;)Z", "", "density", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "getDensity", "(F)Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "defaultQueueContentId", "()Ljava/lang/String;", "localizeContentId", "(Ljava/lang/String;)Ljava/lang/String;", "", "contentIds", "", "refreshDocuments", "(Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/themer/VQStringType;", "type", "shouldDecodeHtml", "getString", "(Lcom/disney/wdpro/virtualqueue/themer/VQStringType;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/themer/VQUrlType;", "getUrl", "(Lcom/disney/wdpro/virtualqueue/themer/VQUrlType;Ljava/lang/String;)Ljava/lang/String;", "", "replacements", "(Lcom/disney/wdpro/virtualqueue/themer/VQStringType;Ljava/util/Map;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/themer/VQSpecialAnimUrlType;", "getSpecialAnimUrlList", "(Lcom/disney/wdpro/virtualqueue/themer/VQSpecialAnimUrlType;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/virtualqueue/themer/VQImageUrlType;", "getImageUrl", "(Lcom/disney/wdpro/virtualqueue/themer/VQImageUrlType;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "imageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/themer/VQIconType;", "Landroid/text/Spanned;", "getPeptasiaIcon", "(Lcom/disney/wdpro/virtualqueue/themer/VQIconType;Ljava/lang/String;)Landroid/text/Spanned;", "Lcom/disney/wdpro/virtualqueue/themer/VQColorType;", "", "getColor", "(Lcom/disney/wdpro/virtualqueue/themer/VQColorType;Ljava/lang/String;)I", "progressState", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ProgressData;", "getProgressData", "(ILjava/lang/String;)Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ProgressData;", "getPositionStaticImage", "conflictType", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConflictData;", "getConflictData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConflictData;", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "getTitleForConflict", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)Ljava/lang/String;", "parkName", "isInlineMessage", "getDetailForConflict", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "getFilterData", "()Ljava/util/List;", "getActiveNetworkConnection", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "Lcom/disney/wdpro/dash/couchbase/j;", "Lcom/disney/wdpro/commons/i18n/a;", "Landroid/content/Context;", "", "queueDocuments", "Ljava/util/Map;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "defaultDetail", "Ljava/lang/String;", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVirtualQueueThemer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueThemer.kt\ncom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Html.kt\nandroidx/core/text/HtmlKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,767:1\n1869#2,2:768\n1563#2:775\n1634#2,3:776\n38#3,5:770\n38#3,5:779\n1#4:784\n*S KotlinDebug\n*F\n+ 1 VirtualQueueThemer.kt\ncom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer\n*L\n106#1:768,2\n524#1:775\n524#1:776,3\n472#1:770,5\n618#1:779,5\n*E\n"})
public final class VirtualQueueThemer {

    @NotNull
    private static final String CURLY_CLOSING_TOKEN = "}";

    @NotNull
    private static final String CURLY_OPENING_TOKEN = "{";
    public static final int QUEUE_PROGRESS_STATE_0 = 0;
    public static final int QUEUE_PROGRESS_STATE_1 = 1;
    public static final int QUEUE_PROGRESS_STATE_2 = 2;
    public static final int QUEUE_PROGRESS_STATE_3 = 3;
    public static final int QUEUE_PROGRESS_STATE_4 = 4;
    public static final int QUEUE_PROGRESS_STATE_EXPIRED = -1;
    public static final int QUEUE_PROGRESS_SUMMONED = 5;

    @NotNull
    private static final String SQUARE_CLOSING_TOKEN = "]";

    @NotNull
    private static final String SQUARE_OPENING_TOKEN = "[";

    @NotNull
    private final j cbEnvironment;

    @NotNull
    private final Context context;

    @NotNull
    private String defaultDetail;

    @NotNull
    private final ImageUrlData.ImageDensity density;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private Map<String, VirtualQueueDocument> queueDocuments;

    @NotNull
    private final VirtualQueueRepository virtualQueueRepository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\"\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer$Companion;", "", "<init>", "()V", "SQUARE_OPENING_TOKEN", "", "SQUARE_CLOSING_TOKEN", "CURLY_OPENING_TOKEN", "CURLY_CLOSING_TOKEN", "QUEUE_PROGRESS_STATE_EXPIRED", "", "QUEUE_PROGRESS_STATE_0", "QUEUE_PROGRESS_STATE_1", "QUEUE_PROGRESS_STATE_2", "QUEUE_PROGRESS_STATE_3", "QUEUE_PROGRESS_STATE_4", "QUEUE_PROGRESS_SUMMONED", "hasTokens", "", "text", "replaceTokens", "textWithTokens", "replacements", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVirtualQueueThemer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueThemer.kt\ncom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,767:1\n216#2,2:768\n*S KotlinDebug\n*F\n+ 1 VirtualQueueThemer.kt\ncom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer$Companion\n*L\n54#1:768,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean hasTokens(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return StringsKt.contains$default(text, VirtualQueueThemer.SQUARE_OPENING_TOKEN, false, 2, (Object) null) || StringsKt.contains$default(text, VirtualQueueThemer.SQUARE_CLOSING_TOKEN, false, 2, (Object) null) || StringsKt.contains$default(text, VirtualQueueThemer.CURLY_OPENING_TOKEN, false, 2, (Object) null) || StringsKt.contains$default(text, VirtualQueueThemer.CURLY_CLOSING_TOKEN, false, 2, (Object) null);
        }

        @NotNull
        public final String replaceTokens(@NotNull String textWithTokens, @NotNull Map<String, ? extends Object> replacements) {
            Intrinsics.checkNotNullParameter(textWithTokens, "textWithTokens");
            Intrinsics.checkNotNullParameter(replacements, "replacements");
            for (Map.Entry<String, ? extends Object> entry : replacements.entrySet()) {
                Iterator it = CollectionsKt.listOf(new String[]{VirtualQueueThemer.SQUARE_OPENING_TOKEN + ((Object) entry.getKey()) + VirtualQueueThemer.SQUARE_CLOSING_TOKEN, VirtualQueueThemer.CURLY_OPENING_TOKEN + ((Object) entry.getKey()) + VirtualQueueThemer.CURLY_CLOSING_TOKEN}).iterator();
                String strReplace$default = textWithTokens;
                while (it.hasNext()) {
                    strReplace$default = StringsKt.replace$default(strReplace$default, (String) it.next(), entry.getValue().toString(), false, 4, (Object) null);
                }
                textWithTokens = strReplace$default;
            }
            return textWithTokens;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[VQStringType.values().length];
            try {
                iArr[VQStringType.CommonAllGuestsAddedAccessibility.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VQStringType.CommonAllGuestsRemovedAccessibility.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VQStringType.CommonCheckedAccessibility.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VQStringType.CommonDimmedViewAccessibility.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VQStringType.CommonGuestMovedAccessibility.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VQStringType.CommonHeadingAccessibility.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VQStringType.CommonPeekViewInstructionalText.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VQStringType.CommonQRCodeAccessibility.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VQStringType.CommonSelectAll.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[VQStringType.CommonPTRTitleAccessibility.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[VQStringType.CommonUncheckedAccessibility.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[VQStringType.CommonVirtualQueueAccessibility.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[VQStringType.CommonVirtualQueueDimmedCheckboxAccessibility.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[VQStringType.CommonVirtualQueueIsMe.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[VQStringType.CommonVirtualQueueSelectAllCheckbox.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[VQStringType.CommonGuestPassAccessibility.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[VQStringType.CommonIdEndingInAccessibility.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[VQStringType.CreatePartyAlternateCta.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[VQStringType.CreatePartyEmptyListDetail.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestAddedAccessibility.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestCheckedAccessibility.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestIneligibleAccessibility.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestMustBeAccessibility.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestRemovedAccessibility.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestUncheckedAccessibility.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[VQStringType.CreatePartyHeader.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[VQStringType.CreatePartyHeaderWithDeepLink.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[VQStringType.CreatePartyImportantAccessibility.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[VQStringType.CreatePartyInstructionalDetail.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[VQStringType.CreatePartyJoinLoading.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[VQStringType.CreatePartyLinkTicketCta.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[VQStringType.CreatePartyLoading.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[VQStringType.CreatePartyMainCta.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[VQStringType.CreatePartyMaxPartySizeExceededMessage.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[VQStringType.CreatePartyNotEligibleHeader.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[VQStringType.CreatePartyNotInPartyHeader.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[VQStringType.CreatePartySelectAll.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[VQStringType.CreatePartyTicketAlternateNameAccessibility.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[VQStringType.CreatePartyTotalGuestsHeader.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[VQStringType.CreatePartyWarningDetail.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[VQStringType.CreatePartyYourPartyHeader.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[VQStringType.CreatePartyYourPartyHeaderAccessibility.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[VQStringType.CreatePartyYourPartySizeHeader.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[VQStringType.CreatePartyIncreaseGuest.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[VQStringType.CreatePartyDecreaseGuest.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[VQStringType.CreatePartyTripPartyTitle.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[VQStringType.CreatePartyTripPartyTitleAccessibility.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[VQStringType.CreatePartyTripPartyAndOthersTitle.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[VQStringType.CreatePartyTripPartyAndOthersTitleAccessibility.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[VQStringType.CreatePartyTripFnfTitle.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[VQStringType.CreatePartyTripFnfTitleAccessibility.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[VQStringType.CreatePartyErrorTitle.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[VQStringType.CreatePartyErrorBody.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[VQStringType.CreatePartyErrorRefresh.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[VQStringType.CreatePartyGuestTripVQRowAccessibilityFormat.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[VQStringType.CreatePartyDisabledAccessibility.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[VQStringType.CreatePartySelectedAccessibility.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[VQStringType.CreatePartyUnselectedAccessibility.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[VQStringType.CreatePartyOpenAccessibility.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[VQStringType.CreatePartyCloseAccessibility.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[VQStringType.CreatePartyCloseAccessibilityAndroid.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[VQStringType.CreatePartyTripFnfCollapsibleDoubleTapCloseHintAccessibility.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[VQStringType.CreatePartyTripFnfCollapsibleDoubleTapOpenHintAccessibility.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[VQStringType.AlternateNotInPartyHeader.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[VQStringType.PassFor.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[VQStringType.TicketFor.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[VQStringType.ConfirmationHeader.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[VQStringType.ConfirmationLoading.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[VQStringType.ConfirmationMainCta.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[VQStringType.ConfirmationFooterBullet1.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[VQStringType.ConfirmationFooterBullet2.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[VQStringType.ConfirmationFooterTitle.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[VQStringType.ConfirmationReturnTimeAllDay.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[VQStringType.ConfirmationReturnTimeWithinHours.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[VQStringType.ConfirmationReturnTimeWithinNextHour.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr[VQStringType.ConfirmationReturnTimeWithinMinutes.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr[VQStringType.DashboardCtaAnalyticsActionName.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr[VQStringType.DashboardDetails.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr[VQStringType.DashboardPrimaryCtaAnalyticsActionName.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr[VQStringType.DashboardPrimaryCtaTitle.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr[VQStringType.DashboardSecondaryCtaAnalyticsActionName.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr[VQStringType.DashboardSecondaryCtaTitle.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr[VQStringType.DashboardTitle.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr[VQStringType.DetailHeader.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr[VQStringType.DetailFooterTitle.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr[VQStringType.DetailFooterBullet1.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr[VQStringType.DetailFooterBullet2.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr[VQStringType.DetailReturnTimeAllDay.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr[VQStringType.DetailReturnTimeWithinHours.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr[VQStringType.DetailReturnTimeWithinNextHour.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr[VQStringType.DetailReturnTimeWithinMinutes.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr[VQStringType.ErrorBannersGenericErrorMessage.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr[VQStringType.ErrorBannersGenericErrorTitle.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr[VQStringType.ErrorBannersJoinErrorMessage.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr[VQStringType.ErrorBannersJoinErrorTitle.ordinal()] = 95;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr[VQStringType.ErrorBannersLandClosedMessage.ordinal()] = 96;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr[VQStringType.ErrorBannersLandClosedTitle.ordinal()] = 97;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr[VQStringType.ErrorBannersRetryErrorMessage.ordinal()] = 98;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr[VQStringType.ErrorBannersRetryErrorTitle.ordinal()] = 99;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr[VQStringType.ErrorBannersMaxPartyExceededMessage.ordinal()] = 100;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr[VQStringType.ErrorBannersMaxPartyExceededTitle.ordinal()] = 101;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr[VQStringType.ErrorBannerNetworkOffline.ordinal()] = 102;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr[VQStringType.HowToVisitDisclaimer.ordinal()] = 103;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr[VQStringType.HowToVisitHeader.ordinal()] = 104;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr[VQStringType.HowToVisitTitle.ordinal()] = 105;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr[VQStringType.HowToVisitBullet1.ordinal()] = 106;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr[VQStringType.HowToVisitBullet2.ordinal()] = 107;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr[VQStringType.HowToVisitBullet3.ordinal()] = 108;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr[VQStringType.HowToVisitMainCta.ordinal()] = 109;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousCancelPartyCta.ordinal()] = 110;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousConfirmationCancel.ordinal()] = 111;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousConfirmationDetail.ordinal()] = 112;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousConfirmationRemove.ordinal()] = 113;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousConfirmationTitle.ordinal()] = 114;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousPartySize.ordinal()] = 115;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousUpdatePartyHeader.ordinal()] = 116;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousUpdatePartyDetail.ordinal()] = 117;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                iArr[VQStringType.LeaveQueueAnonymousUpdatePartyCta.ordinal()] = 118;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                iArr[VQStringType.LeaveQueueConfirmationCancel.ordinal()] = 119;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                iArr[VQStringType.LeaveQueueConfirmationDetail.ordinal()] = 120;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                iArr[VQStringType.LeaveQueueConfirmationRemove.ordinal()] = 121;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                iArr[VQStringType.LeaveQueueConfirmationTitle.ordinal()] = 122;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                iArr[VQStringType.LeaveQueueConfirmationTitlePlural.ordinal()] = 123;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                iArr[VQStringType.LeaveQueueDetail.ordinal()] = 124;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                iArr[VQStringType.LeaveQueueHeader.ordinal()] = 125;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                iArr[VQStringType.LeaveQueueKeepGuestsHeader.ordinal()] = 126;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                iArr[VQStringType.LeaveQueueLoading.ordinal()] = 127;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                iArr[VQStringType.LeaveQueueMainCta.ordinal()] = 128;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                iArr[VQStringType.LeaveQueueRemoveGuestsHeader.ordinal()] = 129;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                iArr[VQStringType.MyLinesBluetoothCta.ordinal()] = 130;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                iArr[VQStringType.MyLinesBluetoothDetail.ordinal()] = 131;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                iArr[VQStringType.MyLinesEmptyCta.ordinal()] = 132;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                iArr[VQStringType.MyLinesEmptyDetail.ordinal()] = 133;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                iArr[VQStringType.MyLinesErrorGeneralDetail.ordinal()] = 134;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                iArr[VQStringType.MyLinesErrorGeneralTitle.ordinal()] = 135;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                iArr[VQStringType.MyLinesErrorQueueClosed.ordinal()] = 136;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                iArr[VQStringType.MyLinesErrorQueuePaused.ordinal()] = 137;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                iArr[VQStringType.MyLinesHeader.ordinal()] = 138;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                iArr[VQStringType.MyLinesJoinAccessibility.ordinal()] = 139;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                iArr[VQStringType.MyLinesLastUpdatedDateFormat.ordinal()] = 140;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                iArr[VQStringType.MyLinesLoading.ordinal()] = 141;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                iArr[VQStringType.MyLinesLoadingAccessibility.ordinal()] = 142;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                iArr[VQStringType.MyLinesLoadingLastUpdated.ordinal()] = 143;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                iArr[VQStringType.MyLinesLocationCta.ordinal()] = 144;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                iArr[VQStringType.MyLinesLocationDetail.ordinal()] = 145;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                iArr[VQStringType.MyLinesNoQueuesDetail.ordinal()] = 146;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                iArr[VQStringType.MyLinesNotificationCta.ordinal()] = 147;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                iArr[VQStringType.MyLinesNotificationDetail.ordinal()] = 148;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                iArr[VQStringType.NsfAllSetTitle.ordinal()] = 149;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                iArr[VQStringType.NsfAllSetTitleAccessibility.ordinal()] = 150;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                iArr[VQStringType.NsfFullName.ordinal()] = 151;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                iArr[VQStringType.NsfHeader.ordinal()] = 152;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                iArr[VQStringType.NsfLoading.ordinal()] = 153;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                iArr[VQStringType.NsfMainCta.ordinal()] = 154;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                iArr[VQStringType.NsfReadyDescription.ordinal()] = 155;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                iArr[VQStringType.NsfReadyHeader.ordinal()] = 156;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                iArr[VQStringType.NsfRemoveCta.ordinal()] = 157;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                iArr[VQStringType.NsfRemoveCtaAccessibility.ordinal()] = 158;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                iArr[VQStringType.NonAttractionHeight.ordinal()] = 159;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                iArr[VQStringType.NonAttractionInfoLinkText.ordinal()] = 160;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                iArr[VQStringType.NonAttractionInfoLinkUrl.ordinal()] = 161;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                iArr[VQStringType.NonAttractionLocatedAt.ordinal()] = 162;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                iArr[VQStringType.NonAttractionPark.ordinal()] = 163;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                iArr[VQStringType.NonAttractionSubpark.ordinal()] = 164;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                iArr[VQStringType.PositionAdmittingGroup.ordinal()] = 165;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                iArr[VQStringType.PositionAdmittingGroupBlank.ordinal()] = 166;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                iArr[VQStringType.PositionAdmittingGroupRange.ordinal()] = 167;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                iArr[VQStringType.PositionAdmittingGroups.ordinal()] = 168;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                iArr[VQStringType.PositionAdmittingGroupSingle.ordinal()] = 169;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                iArr[VQStringType.PositionAnonymousNumberOfGuests.ordinal()] = 170;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                iArr[VQStringType.PositionBackupGroup.ordinal()] = 171;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                iArr[VQStringType.PositionBackupGroupStatus.ordinal()] = 172;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                iArr[VQStringType.PositionDescriptionAccessibility.ordinal()] = 173;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                iArr[VQStringType.PositionDirectionsCta.ordinal()] = 174;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                iArr[VQStringType.PositionDowntimeAlert.ordinal()] = 175;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                iArr[VQStringType.PositionDowntimeBoarding.ordinal()] = 176;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                iArr[VQStringType.PositionEntryCodeCta.ordinal()] = 177;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                iArr[VQStringType.PositionEstimatedWaitRange.ordinal()] = 178;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                iArr[VQStringType.PositionEstimatedWaitSingle.ordinal()] = 179;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                iArr[VQStringType.PositionExperienceAccessibility.ordinal()] = 180;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                iArr[VQStringType.PositionExperienceWithParkAccessibility.ordinal()] = 181;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                iArr[VQStringType.PositionExpired.ordinal()] = 182;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                iArr[VQStringType.PositionFullName.ordinal()] = 183;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                iArr[VQStringType.PositionGroup.ordinal()] = 184;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                iArr[VQStringType.PositionGuestAccessibility.ordinal()] = 185;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                iArr[VQStringType.PositionLoading.ordinal()] = 186;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                iArr[VQStringType.InfoLinkText.ordinal()] = 187;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                iArr[VQStringType.InfoLinkUrl.ordinal()] = 188;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                iArr[VQStringType.PnoMessage.ordinal()] = 189;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                iArr[VQStringType.PositionLoadingFailed.ordinal()] = 190;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                iArr[VQStringType.PositionPartyHeader.ordinal()] = 191;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                iArr[VQStringType.PositionPartyHeaderCloseAccessibility.ordinal()] = 192;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                iArr[VQStringType.PositionPartyHeaderOpenAccessibility.ordinal()] = 193;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                iArr[VQStringType.PositionRedeemCta.ordinal()] = 194;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                iArr[VQStringType.PositionReleasedGroupStatus.ordinal()] = 195;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                iArr[VQStringType.PositionRemoveGuests.ordinal()] = 196;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                iArr[VQStringType.PositionReturnAnytime.ordinal()] = 197;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                iArr[VQStringType.PositionReturnBy.ordinal()] = 198;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                iArr[VQStringType.ProgressLoading.ordinal()] = 199;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                iArr[VQStringType.RedeemAnonymousPartyName.ordinal()] = 200;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                iArr[VQStringType.RedeemAnonymousPartySize.ordinal()] = 201;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                iArr[VQStringType.RedeemFullName.ordinal()] = 202;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                iArr[VQStringType.RedeemGroup.ordinal()] = 203;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                iArr[VQStringType.RedeemGroupAllDay.ordinal()] = 204;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                iArr[VQStringType.RedeemHeaderAccessibility.ordinal()] = 205;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                iArr[VQStringType.RedeemLoading.ordinal()] = 206;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                iArr[VQStringType.RedeemLoadingErrorDetail.ordinal()] = 207;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                iArr[VQStringType.RedeemLoadingErrorTitle.ordinal()] = 208;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                iArr[VQStringType.RedeemMainCta.ordinal()] = 209;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                iArr[VQStringType.RedeemOverviewAccessibility.ordinal()] = 210;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                iArr[VQStringType.RedeemReturnAnytime.ordinal()] = 211;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                iArr[VQStringType.RedeemReturnBy.ordinal()] = 212;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                iArr[VQStringType.RedeemTicketIndicator.ordinal()] = 213;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                iArr[VQStringType.ReviewDetailsAlternateCta.ordinal()] = 214;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                iArr[VQStringType.ReviewDetailsChangePartyCta.ordinal()] = 215;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                iArr[VQStringType.ReviewDetailsHeader.ordinal()] = 216;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                iArr[VQStringType.ReviewDetailsHowToEnterTitle.ordinal()] = 217;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                iArr[VQStringType.ReviewDetailsImportantAccessibility.ordinal()] = 218;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                iArr[VQStringType.ReviewDetailsIneligibleGuestsHeader.ordinal()] = 219;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                iArr[VQStringType.ReviewDetailsIneligibleGuestsWarningText.ordinal()] = 220;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                iArr[VQStringType.ReviewDetailsJoinLoading.ordinal()] = 221;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                iArr[VQStringType.ReviewDetailsLaunching.ordinal()] = 222;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                iArr[VQStringType.ReviewDetailsLoading.ordinal()] = 223;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                iArr[VQStringType.ReviewDetailsMainCta.ordinal()] = 224;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                iArr[VQStringType.ReviewDetailsMaxPartySizeExceeded.ordinal()] = 225;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                iArr[VQStringType.ReviewDetailsNoEligibleGuestsWarning.ordinal()] = 226;
            } catch (NoSuchFieldError unused226) {
            }
            try {
                iArr[VQStringType.ReviewDetailsNoLinkedTickets.ordinal()] = 227;
            } catch (NoSuchFieldError unused227) {
            }
            try {
                iArr[VQStringType.ReviewDetailsRefreshMessage.ordinal()] = 228;
            } catch (NoSuchFieldError unused228) {
            }
            try {
                iArr[VQStringType.ReviewDetailsSelectGuestsWarningText.ordinal()] = 229;
            } catch (NoSuchFieldError unused229) {
            }
            try {
                iArr[VQStringType.ReviewDetailsUpdated.ordinal()] = 230;
            } catch (NoSuchFieldError unused230) {
            }
            try {
                iArr[VQStringType.ReviewDetailsUpdateScreenWarningMessage.ordinal()] = 231;
            } catch (NoSuchFieldError unused231) {
            }
            try {
                iArr[VQStringType.ReviewDetailsUpdateScreenWarningMessageDefault.ordinal()] = 232;
            } catch (NoSuchFieldError unused232) {
            }
            try {
                iArr[VQStringType.ReviewDetailsUpdateScreenWarningTitle.ordinal()] = 233;
            } catch (NoSuchFieldError unused233) {
            }
            try {
                iArr[VQStringType.ReviewDetailsVQHeaderTitle.ordinal()] = 234;
            } catch (NoSuchFieldError unused234) {
            }
            try {
                iArr[VQStringType.ReviewDetailsValidOn.ordinal()] = 235;
            } catch (NoSuchFieldError unused235) {
            }
            try {
                iArr[VQStringType.ReviewDetailsYourPartyHeader.ordinal()] = 236;
            } catch (NoSuchFieldError unused236) {
            }
            try {
                iArr[VQStringType.ReviewDetailsYourPartyHeaderAccessibility.ordinal()] = 237;
            } catch (NoSuchFieldError unused237) {
            }
            try {
                iArr[VQStringType.ReviewDetailsYourPartySizeHeader.ordinal()] = 238;
            } catch (NoSuchFieldError unused238) {
            }
            try {
                iArr[VQStringType.ReviewDetailsQueueUnAvailableMessage.ordinal()] = 239;
            } catch (NoSuchFieldError unused239) {
            }
            try {
                iArr[VQStringType.SelectQueueAdmittingGroup.ordinal()] = 240;
            } catch (NoSuchFieldError unused240) {
            }
            try {
                iArr[VQStringType.SelectQueueAdmittingGroupBlank.ordinal()] = 241;
            } catch (NoSuchFieldError unused241) {
            }
            try {
                iArr[VQStringType.SelectQueueAdmittingGroupRange.ordinal()] = 242;
            } catch (NoSuchFieldError unused242) {
            }
            try {
                iArr[VQStringType.SelectQueueAdmittingGroups.ordinal()] = 243;
            } catch (NoSuchFieldError unused243) {
            }
            try {
                iArr[VQStringType.SelectQueueAdmittingGroupSingle.ordinal()] = 244;
            } catch (NoSuchFieldError unused244) {
            }
            try {
                iArr[VQStringType.SelectQueueDowntimeBoarding.ordinal()] = 245;
            } catch (NoSuchFieldError unused245) {
            }
            try {
                iArr[VQStringType.SelectQueueEnableLocationCta.ordinal()] = 246;
            } catch (NoSuchFieldError unused246) {
            }
            try {
                iArr[VQStringType.SelectQueueEnableLocationDetail.ordinal()] = 247;
            } catch (NoSuchFieldError unused247) {
            }
            try {
                iArr[VQStringType.SelectQueueGuestMustBeAccessibility.ordinal()] = 248;
            } catch (NoSuchFieldError unused248) {
            }
            try {
                iArr[VQStringType.SelectQueueHeightRestrictions.ordinal()] = 249;
            } catch (NoSuchFieldError unused249) {
            }
            try {
                iArr[VQStringType.SelectQueueHowToEnterDetail.ordinal()] = 250;
            } catch (NoSuchFieldError unused250) {
            }
            try {
                iArr[VQStringType.SelectQueueHowToEnterTitle.ordinal()] = 251;
            } catch (NoSuchFieldError unused251) {
            }
            try {
                iArr[VQStringType.SelectQueueImportantAccessibility.ordinal()] = 252;
            } catch (NoSuchFieldError unused252) {
            }
            try {
                iArr[VQStringType.SelectQueueInchesAccessibility.ordinal()] = 253;
            } catch (NoSuchFieldError unused253) {
            }
            try {
                iArr[VQStringType.SelectQueueInchesToReplaceAccessibility.ordinal()] = 254;
            } catch (NoSuchFieldError unused254) {
            }
            try {
                iArr[VQStringType.SelectQueueJoinCta.ordinal()] = 255;
            } catch (NoSuchFieldError unused255) {
            }
            try {
                iArr[VQStringType.SelectQueueLoading.ordinal()] = 256;
            } catch (NoSuchFieldError unused256) {
            }
            try {
                iArr[VQStringType.SelectQueueMyStatusCta.ordinal()] = 257;
            } catch (NoSuchFieldError unused257) {
            }
            try {
                iArr[VQStringType.SelectQueueNextAlert.ordinal()] = 258;
            } catch (NoSuchFieldError unused258) {
            }
            try {
                iArr[VQStringType.SelectQueueNextAlertOpensAt.ordinal()] = 259;
            } catch (NoSuchFieldError unused259) {
            }
            try {
                iArr[VQStringType.SelectQueueNextQueueOpens.ordinal()] = 260;
            } catch (NoSuchFieldError unused260) {
            }
            try {
                iArr[VQStringType.SelectQueueNoLocationDetail.ordinal()] = 261;
            } catch (NoSuchFieldError unused261) {
            }
            try {
                iArr[VQStringType.SelectQueueNoQueuesDetail.ordinal()] = 262;
            } catch (NoSuchFieldError unused262) {
            }
            try {
                iArr[VQStringType.SelectQueueNoQueuesTitle.ordinal()] = 263;
            } catch (NoSuchFieldError unused263) {
            }
            try {
                iArr[VQStringType.SelectQueueNotInRegionDetail.ordinal()] = 264;
            } catch (NoSuchFieldError unused264) {
            }
            try {
                iArr[VQStringType.SelectQueueParkTabAccessibilityAndroid.ordinal()] = 265;
            } catch (NoSuchFieldError unused265) {
            }
            try {
                iArr[VQStringType.SelectQueueParkTabSelectedAccessibilityAndroid.ordinal()] = 266;
            } catch (NoSuchFieldError unused266) {
            }
            try {
                iArr[VQStringType.SelectQueuePartyCreationCta.ordinal()] = 267;
            } catch (NoSuchFieldError unused267) {
            }
            try {
                iArr[VQStringType.SelectQueueProjectedWait.ordinal()] = 268;
            } catch (NoSuchFieldError unused268) {
            }
            try {
                iArr[VQStringType.SelectQueueProjectedWaitRange.ordinal()] = 269;
            } catch (NoSuchFieldError unused269) {
            }
            try {
                iArr[VQStringType.SelectQueueProjectedWaitSingle.ordinal()] = 270;
            } catch (NoSuchFieldError unused270) {
            }
            try {
                iArr[VQStringType.SelectQueueQueueUnavailableMessage.ordinal()] = 271;
            } catch (NoSuchFieldError unused271) {
            }
            try {
                iArr[VQStringType.SelectQueueClosedForTheDay.ordinal()] = 272;
            } catch (NoSuchFieldError unused272) {
            }
            try {
                iArr[VQStringType.SelectQueueTitle.ordinal()] = 273;
            } catch (NoSuchFieldError unused273) {
            }
            try {
                iArr[VQStringType.QueueNonOperationalMessage.ordinal()] = 274;
            } catch (NoSuchFieldError unused274) {
            }
            try {
                iArr[VQStringType.HubBgEndColor.ordinal()] = 275;
            } catch (NoSuchFieldError unused275) {
            }
            try {
                iArr[VQStringType.HubBgStartColor.ordinal()] = 276;
            } catch (NoSuchFieldError unused276) {
            }
            try {
                iArr[VQStringType.HubDescription.ordinal()] = 277;
            } catch (NoSuchFieldError unused277) {
            }
            try {
                iArr[VQStringType.HubHeaderColor.ordinal()] = 278;
            } catch (NoSuchFieldError unused278) {
            }
            try {
                iArr[VQStringType.HubInfoLinkText.ordinal()] = 279;
            } catch (NoSuchFieldError unused279) {
            }
            try {
                iArr[VQStringType.HubInfoLinkUrl.ordinal()] = 280;
            } catch (NoSuchFieldError unused280) {
            }
            try {
                iArr[VQStringType.HubMainCta.ordinal()] = 281;
            } catch (NoSuchFieldError unused281) {
            }
            try {
                iArr[VQStringType.HubNoQueuesDetail.ordinal()] = 282;
            } catch (NoSuchFieldError unused282) {
            }
            try {
                iArr[VQStringType.HubLocatedAt.ordinal()] = 283;
            } catch (NoSuchFieldError unused283) {
            }
            try {
                iArr[VQStringType.HubSubPark.ordinal()] = 284;
            } catch (NoSuchFieldError unused284) {
            }
            try {
                iArr[VQStringType.HubThumbIcon.ordinal()] = 285;
            } catch (NoSuchFieldError unused285) {
            }
            try {
                iArr[VQStringType.HubThumbUrl.ordinal()] = 286;
            } catch (NoSuchFieldError unused286) {
            }
            try {
                iArr[VQStringType.HubBackButtonAccessibility.ordinal()] = 287;
            } catch (NoSuchFieldError unused287) {
            }
            try {
                iArr[VQStringType.TipboardGroupingName.ordinal()] = 288;
            } catch (NoSuchFieldError unused288) {
            }
            try {
                iArr[VQStringType.TipboardGroupingLinkHub.ordinal()] = 289;
            } catch (NoSuchFieldError unused289) {
            }
            try {
                iArr[VQStringType.TipboardGroupingLinkSingle.ordinal()] = 290;
            } catch (NoSuchFieldError unused290) {
            }
            try {
                iArr[VQStringType.TipboardGroupingLinkMultiple.ordinal()] = 291;
            } catch (NoSuchFieldError unused291) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VQUrlType.values().length];
            try {
                iArr2[VQUrlType.CommonApiBaseUrl.ordinal()] = 1;
            } catch (NoSuchFieldError unused292) {
            }
            try {
                iArr2[VQUrlType.CommonBaseAssetPath.ordinal()] = 2;
            } catch (NoSuchFieldError unused293) {
            }
            try {
                iArr2[VQUrlType.CommonLoadingAnimUrl.ordinal()] = 3;
            } catch (NoSuchFieldError unused294) {
            }
            try {
                iArr2[VQUrlType.DashboardCtaDeeplinkUrl.ordinal()] = 4;
            } catch (NoSuchFieldError unused295) {
            }
            try {
                iArr2[VQUrlType.DashboardPrimaryCtaDeeplinkUrl.ordinal()] = 5;
            } catch (NoSuchFieldError unused296) {
            }
            try {
                iArr2[VQUrlType.DashboardSecondaryCtaDeeplinkUrl.ordinal()] = 6;
            } catch (NoSuchFieldError unused297) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[VQSpecialAnimUrlType.values().length];
            try {
                iArr3[VQSpecialAnimUrlType.HumorAnimUrls.ordinal()] = 1;
            } catch (NoSuchFieldError unused298) {
            }
            try {
                iArr3[VQSpecialAnimUrlType.IdleAnimUrls.ordinal()] = 2;
            } catch (NoSuchFieldError unused299) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[VQImageUrlType.values().length];
            try {
                iArr4[VQImageUrlType.DashboardBannerImageUrl.ordinal()] = 1;
            } catch (NoSuchFieldError unused300) {
            }
            try {
                iArr4[VQImageUrlType.HowToVisitImageUrl.ordinal()] = 2;
            } catch (NoSuchFieldError unused301) {
            }
            try {
                iArr4[VQImageUrlType.RedeemHeaderImageUrl.ordinal()] = 3;
            } catch (NoSuchFieldError unused302) {
            }
            try {
                iArr4[VQImageUrlType.RedeemImageUrl.ordinal()] = 4;
            } catch (NoSuchFieldError unused303) {
            }
            try {
                iArr4[VQImageUrlType.SelectQueueThumbUrl.ordinal()] = 5;
            } catch (NoSuchFieldError unused304) {
            }
            try {
                iArr4[VQImageUrlType.HubThumbUrlData.ordinal()] = 6;
            } catch (NoSuchFieldError unused305) {
            }
            try {
                iArr4[VQImageUrlType.HubBackgroundImageUrlData.ordinal()] = 7;
            } catch (NoSuchFieldError unused306) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[VQIconType.values().length];
            try {
                iArr5[VQIconType.CommonMinusIcon.ordinal()] = 1;
            } catch (NoSuchFieldError unused307) {
            }
            try {
                iArr5[VQIconType.CommonPlusIcon.ordinal()] = 2;
            } catch (NoSuchFieldError unused308) {
            }
            try {
                iArr5[VQIconType.CommonRefreshIcon.ordinal()] = 3;
            } catch (NoSuchFieldError unused309) {
            }
            try {
                iArr5[VQIconType.CommonVQIcon.ordinal()] = 4;
            } catch (NoSuchFieldError unused310) {
            }
            try {
                iArr5[VQIconType.CommonWarningIcon.ordinal()] = 5;
            } catch (NoSuchFieldError unused311) {
            }
            try {
                iArr5[VQIconType.CommonChevronIcon.ordinal()] = 6;
            } catch (NoSuchFieldError unused312) {
            }
            try {
                iArr5[VQIconType.ConfirmationFooterBullet1Icon.ordinal()] = 7;
            } catch (NoSuchFieldError unused313) {
            }
            try {
                iArr5[VQIconType.ConfirmationFooterBullet2Icon.ordinal()] = 8;
            } catch (NoSuchFieldError unused314) {
            }
            try {
                iArr5[VQIconType.CreatePartyGuestPassIcon.ordinal()] = 9;
            } catch (NoSuchFieldError unused315) {
            }
            try {
                iArr5[VQIconType.CreatePartyMaxPartyIcon.ordinal()] = 10;
            } catch (NoSuchFieldError unused316) {
            }
            try {
                iArr5[VQIconType.CreatePartyParkingIcon.ordinal()] = 11;
            } catch (NoSuchFieldError unused317) {
            }
            try {
                iArr5[VQIconType.CreatePartyPassIcon.ordinal()] = 12;
            } catch (NoSuchFieldError unused318) {
            }
            try {
                iArr5[VQIconType.CreatePartySpecialEventIcon.ordinal()] = 13;
            } catch (NoSuchFieldError unused319) {
            }
            try {
                iArr5[VQIconType.CreatePartyTicketIcon.ordinal()] = 14;
            } catch (NoSuchFieldError unused320) {
            }
            try {
                iArr5[VQIconType.CreatePartyDownArrowIcon.ordinal()] = 15;
            } catch (NoSuchFieldError unused321) {
            }
            try {
                iArr5[VQIconType.CreatePartyRightArrowIcon.ordinal()] = 16;
            } catch (NoSuchFieldError unused322) {
            }
            try {
                iArr5[VQIconType.DetailFooterBullet1Icon.ordinal()] = 17;
            } catch (NoSuchFieldError unused323) {
            }
            try {
                iArr5[VQIconType.DetailFooterBullet2Icon.ordinal()] = 18;
            } catch (NoSuchFieldError unused324) {
            }
            try {
                iArr5[VQIconType.HowToVisitBullet1Icon.ordinal()] = 19;
            } catch (NoSuchFieldError unused325) {
            }
            try {
                iArr5[VQIconType.HowToVisitBullet2Icon.ordinal()] = 20;
            } catch (NoSuchFieldError unused326) {
            }
            try {
                iArr5[VQIconType.HowToVisitBullet3Icon.ordinal()] = 21;
            } catch (NoSuchFieldError unused327) {
            }
            try {
                iArr5[VQIconType.HowToVisitPlaceholderIcon.ordinal()] = 22;
            } catch (NoSuchFieldError unused328) {
            }
            try {
                iArr5[VQIconType.MyLinesBluetoothIcon.ordinal()] = 23;
            } catch (NoSuchFieldError unused329) {
            }
            try {
                iArr5[VQIconType.MyLinesHeaderAddIcon.ordinal()] = 24;
            } catch (NoSuchFieldError unused330) {
            }
            try {
                iArr5[VQIconType.MyLinesLocationIcon.ordinal()] = 25;
            } catch (NoSuchFieldError unused331) {
            }
            try {
                iArr5[VQIconType.MyLinesNotificationIcon.ordinal()] = 26;
            } catch (NoSuchFieldError unused332) {
            }
            try {
                iArr5[VQIconType.PositionBackupGroupIcon.ordinal()] = 27;
            } catch (NoSuchFieldError unused333) {
            }
            try {
                iArr5[VQIconType.PositionImagePlaceholderIcon.ordinal()] = 28;
            } catch (NoSuchFieldError unused334) {
            }
            try {
                iArr5[VQIconType.PositionReleasedGroupIcon.ordinal()] = 29;
            } catch (NoSuchFieldError unused335) {
            }
            try {
                iArr5[VQIconType.ReviewDetailsIneligibleGuestsIcon.ordinal()] = 30;
            } catch (NoSuchFieldError unused336) {
            }
            try {
                iArr5[VQIconType.ReviewDetailsSelectGuestsIcon.ordinal()] = 31;
            } catch (NoSuchFieldError unused337) {
            }
            try {
                iArr5[VQIconType.SelectQueueEnableLocationIcon.ordinal()] = 32;
            } catch (NoSuchFieldError unused338) {
            }
            try {
                iArr5[VQIconType.SelectQueueNotInRegionIcon.ordinal()] = 33;
            } catch (NoSuchFieldError unused339) {
            }
            try {
                iArr5[VQIconType.SelectQueueNoQueuesIcon.ordinal()] = 34;
            } catch (NoSuchFieldError unused340) {
            }
            try {
                iArr5[VQIconType.SelectQueueThumbIcon.ordinal()] = 35;
            } catch (NoSuchFieldError unused341) {
            }
            try {
                iArr5[VQIconType.SelectQueueUnavailableIcon.ordinal()] = 36;
            } catch (NoSuchFieldError unused342) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[VQColorType.values().length];
            try {
                iArr6[VQColorType.RedeemBgEndColor.ordinal()] = 1;
            } catch (NoSuchFieldError unused343) {
            }
            try {
                iArr6[VQColorType.RedeemBgStartColor.ordinal()] = 2;
            } catch (NoSuchFieldError unused344) {
            }
            try {
                iArr6[VQColorType.RedeemBgTextColor.ordinal()] = 3;
            } catch (NoSuchFieldError unused345) {
            }
            try {
                iArr6[VQColorType.RedeemPlaceholderBgColor.ordinal()] = 4;
            } catch (NoSuchFieldError unused346) {
            }
            try {
                iArr6[VQColorType.RedeemPlaceholderIconColor.ordinal()] = 5;
            } catch (NoSuchFieldError unused347) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    @Inject
    public VirtualQueueThemer(@NotNull n nVar, @NotNull VirtualQueueRepository virtualQueueRepository, @NotNull j jVar, @NotNull a aVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(jVar, "cbEnvironment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(context, "context");
        this.parkAppConfiguration = nVar;
        this.virtualQueueRepository = virtualQueueRepository;
        this.cbEnvironment = jVar;
        this.disneyLocale = aVar;
        this.context = context;
        this.queueDocuments = new LinkedHashMap();
        this.density = getDensity(context.getResources().getDisplayMetrics().density);
        this.defaultDetail = "";
    }

    public static /* synthetic */ int getColor$default(VirtualQueueThemer virtualQueueThemer, VQColorType vQColorType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getColor(vQColorType, str);
    }

    public static /* synthetic */ ConflictData getConflictData$default(VirtualQueueThemer virtualQueueThemer, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return virtualQueueThemer.getConflictData(str, str2);
    }

    public static /* synthetic */ String getDetailForConflict$default(VirtualQueueThemer virtualQueueThemer, String str, Queue queue, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return virtualQueueThemer.getDetailForConflict(str, queue, str2, z);
    }

    public static /* synthetic */ String getImageUrl$default(VirtualQueueThemer virtualQueueThemer, VQImageUrlType vQImageUrlType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getImageUrl(vQImageUrlType, str);
    }

    public static /* synthetic */ Spanned getPeptasiaIcon$default(VirtualQueueThemer virtualQueueThemer, VQIconType vQIconType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getPeptasiaIcon(vQIconType, str);
    }

    public static /* synthetic */ String getPositionStaticImage$default(VirtualQueueThemer virtualQueueThemer, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return virtualQueueThemer.getPositionStaticImage(str);
    }

    public static /* synthetic */ ProgressData getProgressData$default(VirtualQueueThemer virtualQueueThemer, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getProgressData(i, str);
    }

    private final VirtualQueueDocument getQueueDocument(String contentId) {
        String strLocalizeContentId = localizeContentId(contentId);
        if (StringsKt.isBlank(strLocalizeContentId)) {
            strLocalizeContentId = defaultQueueContentId();
        }
        if (!this.queueDocuments.containsKey(strLocalizeContentId) && !loadDocument(strLocalizeContentId)) {
            if (Intrinsics.areEqual(strLocalizeContentId, defaultQueueContentId())) {
                return null;
            }
            return getQueueDocument(defaultQueueContentId());
        }
        return this.queueDocuments.get(strLocalizeContentId);
    }

    public static /* synthetic */ List getSpecialAnimUrlList$default(VirtualQueueThemer virtualQueueThemer, VQSpecialAnimUrlType vQSpecialAnimUrlType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getSpecialAnimUrlList(vQSpecialAnimUrlType, str);
    }

    public static /* synthetic */ String getString$default(VirtualQueueThemer virtualQueueThemer, VQStringType vQStringType, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return virtualQueueThemer.getString(vQStringType, str, z);
    }

    public static /* synthetic */ String getUrl$default(VirtualQueueThemer virtualQueueThemer, VQUrlType vQUrlType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return virtualQueueThemer.getUrl(vQUrlType, str);
    }

    private final boolean loadDocument(String contentId) {
        VirtualQueueDocument queueInfo = this.virtualQueueRepository.getQueueInfo(contentId);
        if (queueInfo == null) {
            return false;
        }
        this.queueDocuments.put(contentId, queueInfo);
        return true;
    }

    @NotNull
    public final String defaultQueueContentId() {
        String str;
        String strL = this.cbEnvironment.l();
        Intrinsics.checkNotNullExpressionValue(strL, "getSyncGatewayDBSuffix(...)");
        if (StringsKt.contains$default(strL, "latest", false, 2, (Object) null)) {
            str = VirtualQueueConstants.DEFAULT_QUEUE_CONTENT_LATEST_SUFFIX;
        } else {
            String strL2 = this.cbEnvironment.l();
            Intrinsics.checkNotNullExpressionValue(strL2, "getSyncGatewayDBSuffix(...)");
            str = (!StringsKt.contains$default(strL2, "stage", false, 2, (Object) null) && this.cbEnvironment.l().equals("")) ? "" : VirtualQueueConstants.DEFAULT_QUEUE_CONTENT_STAGE_SUFFIX;
        }
        String str2 = Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR) ? VirtualQueueConstants.DEFAULT_QUEUE_CHANNEL_PREFIX_DLR : VirtualQueueConstants.DEFAULT_QUEUE_CHANNEL_PREFIX_WDW;
        String string = this.disneyLocale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return str2 + "." + lowerCase + ".vq_default" + str;
    }

    @Nullable
    public final String getActiveNetworkConnection() {
        return CommonExtensionsKt.getActiveNetworkConnection(this.context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int getColor(@NotNull VQColorType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        String bgEndColor;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            int i = WhenMappings.$EnumSwitchMapping$5[type.ordinal()];
            if (i == 1) {
                bgEndColor = queueDocument.getRedeem().getBgEndColor();
            } else if (i == 2) {
                bgEndColor = queueDocument.getRedeem().getBgStartColor();
            } else if (i == 3) {
                bgEndColor = queueDocument.getRedeem().getBgTextColor();
            } else if (i == 4) {
                bgEndColor = queueDocument.getRedeem().getPlaceholderBgColor();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                bgEndColor = queueDocument.getRedeem().getPlaceholderIconColor();
            }
        } else {
            bgEndColor = null;
        }
        if (bgEndColor == null) {
            if (!StringsKt.isBlank(contentId)) {
                return getColor(type, "");
            }
            bgEndColor = "white";
        }
        try {
            return Color.parseColor(bgEndColor);
        } catch (IllegalArgumentException unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0068 A[SYNTHETIC] */
    @NotNull
    public final ConflictData getConflictData(@NotNull String conflictType, @NotNull String contentId) {
        List<ConflictData> conflicts;
        ConflictData conflictData;
        Iterator<T> it;
        Object next;
        String detail;
        Object next2;
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            List<ConflictData> conflicts2 = queueDocument.getNsf().getConflicts();
            ConflictData conflictData2 = null;
            Object obj = null;
            if (conflicts2 != null) {
                Iterator<T> it2 = conflicts2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((ConflictData) next2).getType(), conflictType));
                conflictData = (ConflictData) next2;
                if (conflictData == null) {
                    conflicts = queueDocument.getNsf().getConflicts();
                    if (conflicts != null) {
                        it = conflicts.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((ConflictData) next).getType(), Conflict.UNKNOWN_CONFLICT_TYPE));
                        conflictData = (ConflictData) next;
                    } else {
                        conflictData = null;
                    }
                }
            } else {
                conflicts = queueDocument.getNsf().getConflicts();
                if (conflicts != null) {
                    it = conflicts.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ConflictData) next).getType(), Conflict.UNKNOWN_CONFLICT_TYPE));
                    conflictData = (ConflictData) next;
                } else {
                    conflictData = null;
                }
            }
            List<ConflictData> conflicts3 = queueDocument.getNsf().getConflicts();
            if (conflicts3 != null) {
                for (Object obj2 : conflicts3) {
                    if (Intrinsics.areEqual(((ConflictData) obj2).getType(), Conflict.UNKNOWN_CONFLICT_TYPE)) {
                        obj = obj2;
                        break;
                    }
                }
                conflictData2 = (ConflictData) obj;
            }
            if (conflictData2 == null || (detail = conflictData2.getDetail()) == null) {
                detail = "";
            }
            this.defaultDetail = detail;
            if (conflictData == null) {
                if (StringsKt.isBlank(contentId)) {
                    new ConflictData();
                } else {
                    conflictData = getConflictData(conflictType, "");
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (conflictData != null) {
                return conflictData;
            }
        }
        return new ConflictData();
    }

    @NotNull
    public final ImageUrlData.ImageDensity getDensity() {
        return this.density;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[PHI: r7
  0x0064: PHI (r7v6 java.lang.String) = (r7v2 java.lang.String), (r7v3 java.lang.String), (r7v4 java.lang.String), (r7v7 java.lang.String) binds: [B:38:0x008e, B:35:0x0087, B:31:0x007e, B:21:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public final String getDetailForConflict(@NotNull String conflictType, @NotNull Queue queue, @NotNull String parkName, boolean isInlineMessage) {
        String detail;
        String strReplaceTokens;
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        ConflictData conflictData = getConflictData(conflictType, queue.getContentId());
        String detailWithTokens = conflictData.getDetailWithTokens();
        String str = "";
        if (detailWithTokens == null) {
            detailWithTokens = "";
        }
        String detailWithTokensInline = conflictData.getDetailWithTokensInline();
        if (detailWithTokensInline == null) {
            detailWithTokensInline = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!StringsKt.isBlank(queue.getName())) {
            linkedHashMap.put("experienceName", queue.getName());
        }
        if (!StringsKt.isBlank(parkName)) {
            linkedHashMap.put("parkName", parkName);
        }
        if (isInlineMessage && !StringsKt.isBlank(detailWithTokensInline)) {
            Companion companion = INSTANCE;
            strReplaceTokens = companion.replaceTokens(detailWithTokensInline, linkedHashMap);
            if (companion.hasTokens(strReplaceTokens)) {
                detail = conflictData.getDetailInline();
                if (detail != null) {
                    str = detail;
                }
                strReplaceTokens = str;
            }
        } else if (StringsKt.isBlank(detailWithTokens)) {
            if (!isInlineMessage ? (detail = conflictData.getDetail()) != null : (detail = conflictData.getDetailInline()) != null) {
                str = detail;
            }
            strReplaceTokens = str;
        } else {
            Companion companion2 = INSTANCE;
            strReplaceTokens = companion2.replaceTokens(detailWithTokens, linkedHashMap);
            if (companion2.hasTokens(strReplaceTokens)) {
                detail = conflictData.getDetail();
                if (detail != null) {
                    str = detail;
                }
                strReplaceTokens = str;
            }
        }
        return strReplaceTokens.length() == 0 ? this.defaultDetail : strReplaceTokens;
    }

    @NotNull
    public final List<FilterData> getFilterData() {
        List<FilterData> filters;
        VirtualQueueDocument queueDocument = getQueueDocument(defaultQueueContentId());
        return (queueDocument == null || (filters = queueDocument.getFilters()) == null) ? CollectionsKt.emptyList() : filters;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getImageUrl(@NotNull VQImageUrlType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        ImageUrlData bannerImageUrlData;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            getUrl(VQUrlType.CommonBaseAssetPath, defaultQueueContentId());
            switch (WhenMappings.$EnumSwitchMapping$3[type.ordinal()]) {
                case 1:
                    bannerImageUrlData = queueDocument.getDashboard().getBannerImageUrlData();
                    break;
                case 2:
                    bannerImageUrlData = queueDocument.getHowToVisit().getBannerImageData();
                    break;
                case 3:
                    bannerImageUrlData = queueDocument.getRedeem().getHeaderImageUrlData();
                    break;
                case 4:
                    bannerImageUrlData = queueDocument.getRedeem().getImageUrlData();
                    break;
                case 5:
                    bannerImageUrlData = queueDocument.getSelectQueue().getThumbUrlData();
                    break;
                case 6:
                    bannerImageUrlData = queueDocument.getHub().getThumbUrlData();
                    break;
                case 7:
                    bannerImageUrlData = queueDocument.getHub().getBackgroundImageUrlData();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            bannerImageUrlData = null;
        }
        String strUrl = bannerImageUrlData != null ? bannerImageUrlData.url(this.density) : null;
        if (strUrl == null) {
            return !StringsKt.isBlank(contentId) ? getImageUrl$default(this, type, null, 2, null) : "";
        }
        return strUrl;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Spanned getPeptasiaIcon(@NotNull VQIconType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        String minusIcon;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            switch (WhenMappings.$EnumSwitchMapping$4[type.ordinal()]) {
                case 1:
                    minusIcon = queueDocument.getCommon().getIcons().getMinusIcon();
                    break;
                case 2:
                    minusIcon = queueDocument.getCommon().getIcons().getPlusIcon();
                    break;
                case 3:
                    minusIcon = queueDocument.getCommon().getIcons().getRefreshIcon();
                    break;
                case 4:
                    minusIcon = queueDocument.getCommon().getIcons().getVqIcon();
                    break;
                case 5:
                    minusIcon = queueDocument.getCommon().getIcons().getWarningIcon();
                    break;
                case 6:
                    minusIcon = queueDocument.getCommon().getIcons().getChevronIcon();
                    break;
                case 7:
                    minusIcon = queueDocument.getConfirmation().getIcons().getFooterBullet1Icon();
                    break;
                case 8:
                    minusIcon = queueDocument.getConfirmation().getIcons().getFooterBullet2Icon();
                    break;
                case 9:
                    minusIcon = queueDocument.getCreateParty().getIcons().getGuestPassIcon();
                    break;
                case 10:
                    minusIcon = queueDocument.getCreateParty().getIcons().getMaxPartyIcon();
                    break;
                case 11:
                    minusIcon = queueDocument.getCreateParty().getIcons().getParkingIcon();
                    break;
                case 12:
                    minusIcon = queueDocument.getCreateParty().getIcons().getPassIcon();
                    break;
                case 13:
                    minusIcon = queueDocument.getCreateParty().getIcons().getSpecialEventIcon();
                    break;
                case 14:
                    minusIcon = queueDocument.getCreateParty().getIcons().getTicketIcon();
                    break;
                case 15:
                    minusIcon = queueDocument.getCreateParty().getIcons().getNorgieDownArrow();
                    break;
                case 16:
                    minusIcon = queueDocument.getCreateParty().getIcons().getNorgieRightArrow();
                    break;
                case 17:
                    minusIcon = queueDocument.getDetail().getIcons().getFooterBullet1Icon();
                    break;
                case 18:
                    minusIcon = queueDocument.getDetail().getIcons().getFooterBullet2Icon();
                    break;
                case 19:
                    minusIcon = queueDocument.getHowToVisit().getIcons().getBullet1Icon();
                    break;
                case 20:
                    minusIcon = queueDocument.getHowToVisit().getIcons().getBullet2Icon();
                    break;
                case 21:
                    minusIcon = queueDocument.getHowToVisit().getIcons().getBullet3Icon();
                    break;
                case 22:
                    minusIcon = queueDocument.getHowToVisit().getIcons().getImagePlaceholderIcon();
                    break;
                case 23:
                    minusIcon = queueDocument.getMyLines().getIcons().getBluetoothIcon();
                    break;
                case 24:
                    minusIcon = queueDocument.getMyLines().getIcons().getHeaderAddIcon();
                    break;
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                    minusIcon = queueDocument.getMyLines().getIcons().getLocationIcon();
                    break;
                case 26:
                    minusIcon = queueDocument.getMyLines().getIcons().getNotificationIcon();
                    break;
                case 27:
                    minusIcon = queueDocument.getPosition().getIcons().getBackupGroupIcon();
                    break;
                case Player.COMMAND_GET_TEXT /* 28 */:
                    minusIcon = queueDocument.getPosition().getIcons().getImagePlaceholderIcon();
                    break;
                case 29:
                    minusIcon = queueDocument.getPosition().getIcons().getReleasedGroupIcon();
                    break;
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                    minusIcon = queueDocument.getReviewDetails().getIcons().getIneligibleGuestsIcon();
                    break;
                case 31:
                    minusIcon = queueDocument.getReviewDetails().getIcons().getSelectGuestsIcon();
                    break;
                case 32:
                    minusIcon = queueDocument.getSelectQueue().getIcons().getEnableLocationIcon();
                    break;
                case 33:
                    minusIcon = queueDocument.getSelectQueue().getIcons().getNotInRegionIcon();
                    break;
                case 34:
                    minusIcon = queueDocument.getHowToVisit().getIcons().getImagePlaceholderIcon();
                    break;
                case 35:
                    minusIcon = queueDocument.getSelectQueue().getIcons().getThumbIcon();
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    minusIcon = queueDocument.getSelectQueue().getIcons().getQueueUnavailableIcon();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            minusIcon = null;
        }
        if (minusIcon == null) {
            minusIcon = "";
            if (!StringsKt.isBlank(contentId)) {
                return getPeptasiaIcon(type, "");
            }
        }
        return b.b(minusIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
    }

    @NotNull
    public final String getPositionStaticImage(@NotNull String contentId) {
        PositionData position;
        ImageUrlData staticImageUrlData;
        String imageUrl;
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        return (queueDocument == null || (position = queueDocument.getPosition()) == null || (staticImageUrlData = position.getStaticImageUrlData()) == null || (imageUrl = getImageUrl(staticImageUrlData)) == null) ? "" : imageUrl;
    }

    @NotNull
    public final ProgressData getProgressData(int progressState, @NotNull String contentId) {
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            List<ProgressData> progress = queueDocument.getPosition().getProgress();
            ProgressData progressData = progress != null ? (ProgressData) CollectionsKt.getOrNull(progress, progressState) : null;
            if (progressData == null) {
                if (StringsKt.isBlank(contentId)) {
                    new ProgressData();
                } else {
                    progressData = getProgressData(progressState, "");
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (progressData != null) {
                return progressData;
            }
        }
        return new ProgressData();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<String> getSpecialAnimUrlList(@NotNull VQSpecialAnimUrlType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        List<String> humorAnimUrls;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            String url = getUrl(VQUrlType.CommonBaseAssetPath, defaultQueueContentId());
            int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
            if (i == 1) {
                humorAnimUrls = queueDocument.getPosition().getHumorAnimUrls();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                humorAnimUrls = queueDocument.getPosition().getIdleAnimUrls();
            }
            if (humorAnimUrls != null) {
                List<String> list = humorAnimUrls;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(url + ((String) it.next()));
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getString(@NotNull VQStringType type, @NotNull String contentId, boolean shouldDecodeHtml) throws NoWhenBranchMatchedException {
        String allGuestsAddedAccessibility;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getAllGuestsAddedAccessibility();
                    break;
                case 2:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getAllGuestsRemovedAccessibility();
                    break;
                case 3:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getCheckedAccessibility();
                    break;
                case 4:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getDimmedViewAccessibility();
                    break;
                case 5:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getGuestMovedAccessibility();
                    break;
                case 6:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getHeadingAccessibility();
                    break;
                case 7:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getPeekViewInstructionalText();
                    break;
                case 8:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getQrCodeAccessibility();
                    break;
                case 9:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getSelectAll();
                    break;
                case 10:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getPtrTitleAccessibility();
                    break;
                case 11:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getUncheckedAccessibilityAndroid();
                    break;
                case 12:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getVirtualQueueAccessibility();
                    break;
                case 13:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getDimmedCheckboxAccessibility();
                    break;
                case 14:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getIsMe();
                    break;
                case 15:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getSelectAllCheckbox();
                    break;
                case 16:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getGuestPassAccessibility();
                    break;
                case 17:
                    allGuestsAddedAccessibility = queueDocument.getCommon().getIdEndingInAccessibility();
                    break;
                case 18:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getAlternateCta();
                    break;
                case 19:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getEmptyListDetail();
                    break;
                case 20:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestAddedAccessibility();
                    break;
                case 21:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestCheckedAccessibility();
                    break;
                case 22:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestIneligibleAccessibility();
                    break;
                case 23:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestMustBeAccessibility();
                    break;
                case 24:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestRemovedAccessibility();
                    break;
                case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestUncheckedAccessibilityAndroid();
                    break;
                case 26:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getHeader();
                    break;
                case 27:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getHeaderWithDeepLink();
                    break;
                case Player.COMMAND_GET_TEXT /* 28 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getImportantAccessibility();
                    break;
                case 29:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestCountInstructionalDetail();
                    break;
                case Player.COMMAND_GET_TRACK_INFOS /* 30 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getJoinLoading();
                    break;
                case 31:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getLinkTicketCta();
                    break;
                case 32:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getLoading();
                    break;
                case 33:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getMainCta();
                    break;
                case 34:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getMaxPartySizeExceededMessage();
                    break;
                case 35:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getNotEligibleHeader();
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getNotInPartyHeader();
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getSelectAll();
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTicketAlternateNameAccessibility();
                    break;
                case 39:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTotalGuestsHeader();
                    break;
                case 40:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestCountWarningDetail();
                    break;
                case 41:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getYourPartyHeader();
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getYourPartyHeaderAccessibility();
                    break;
                case 43:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getYourPartySizeHeader();
                    break;
                case 44:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getAnonymousIncreaseGuestsButtonAccessibility();
                    break;
                case 45:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getAnonymousDecreaseGuestsButtonAccessibility();
                    break;
                case 46:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripPartyTitle();
                    break;
                case 47:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripPartyTitleAccessibility();
                    break;
                case 48:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripPartyAndOthersTitle();
                    break;
                case 49:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripPartyAndOthersTitleAccessibility();
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripFnfTitle();
                    break;
                case 51:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripFnfTitleAccessibility();
                    break;
                case 52:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getErrorTitle();
                    break;
                case 53:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getErrorBody();
                    break;
                case 54:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getErrorRefresh();
                    break;
                case 55:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getGuestTripVQRowAccessibilityFormat();
                    break;
                case 56:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getDisabledAccessibility();
                    break;
                case 57:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getSelectedAccessibility();
                    break;
                case 58:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getUnselectedAccessibility();
                    break;
                case 59:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getOpenAccessibility();
                    break;
                case 60:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getCloseAccessibility();
                    break;
                case 61:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getCloseAccessibilityAndroid();
                    break;
                case 62:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripFnfCollapsibleDoubleTapCloseHintAccessibility();
                    break;
                case 63:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTripFnfCollapsibleDoubleTapOpenHintAccessibility();
                    break;
                case 64:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getAlternateNotInPartyHeader();
                    break;
                case 65:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getPassFor();
                    break;
                case 66:
                    allGuestsAddedAccessibility = queueDocument.getCreateParty().getTicketFor();
                    break;
                case 67:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getHeader();
                    break;
                case 68:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getLoading();
                    break;
                case 69:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getMainCta();
                    break;
                case 70:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getFooterBullet1();
                    break;
                case TsExtractor.TS_SYNC_BYTE /* 71 */:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getFooterBullet2();
                    break;
                case 72:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getFooterTitle();
                    break;
                case 73:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getReturnTimeAllDay();
                    break;
                case 74:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getReturnTimeWithinHours();
                    break;
                case 75:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getReturnTimeWithinNextHour();
                    break;
                case 76:
                    allGuestsAddedAccessibility = queueDocument.getConfirmation().getReturnTimeWithinMinutes();
                    break;
                case 77:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getCtaAnalyticsActionName();
                    break;
                case 78:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getDetails();
                    break;
                case 79:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getPrimaryCtaAnalyticsActionName();
                    break;
                case 80:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getPrimaryCtaTitle();
                    break;
                case 81:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getSecondaryCtaAnalyticsActionName();
                    break;
                case 82:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getSecondaryCtaTitle();
                    break;
                case 83:
                    allGuestsAddedAccessibility = queueDocument.getDashboard().getTitle();
                    break;
                case 84:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getHeader();
                    break;
                case 85:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getFooterTitle();
                    break;
                case 86:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getFooterBullet1();
                    break;
                case 87:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getFooterBullet2();
                    break;
                case 88:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getReturnTimeAllDay();
                    break;
                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getReturnTimeWithinHours();
                    break;
                case 90:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getReturnTimeWithinNextHour();
                    break;
                case 91:
                    allGuestsAddedAccessibility = queueDocument.getDetail().getReturnTimeWithinMinutes();
                    break;
                case 92:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getGenericErrorMessage();
                    break;
                case 93:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getGenericErrorTitle();
                    break;
                case 94:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getJoinErrorMessage();
                    break;
                case 95:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getJoinErrorTitle();
                    break;
                case 96:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getLandClosedMessage();
                    break;
                case 97:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getLandClosedTitle();
                    break;
                case 98:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getRetryErrorMessage();
                    break;
                case 99:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getGenericErrorTitle();
                    break;
                case 100:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getMaxPartySizeExceededMessage();
                    break;
                case 101:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getMaxPartySizeExceededTitle();
                    break;
                case 102:
                    allGuestsAddedAccessibility = queueDocument.getErrorBanners().getOffline();
                    break;
                case 103:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getDisclaimer();
                    break;
                case 104:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getHeader();
                    break;
                case 105:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getTitle();
                    break;
                case 106:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getBullet1();
                    break;
                case 107:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getBullet2();
                    break;
                case 108:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getBullet3();
                    break;
                case 109:
                    allGuestsAddedAccessibility = queueDocument.getHowToVisit().getMainCta();
                    break;
                case 110:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousCancelPartyCta();
                    break;
                case 111:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousConfirmationCancel();
                    break;
                case 112:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousConfirmationDetail();
                    break;
                case 113:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousConfirmationRemove();
                    break;
                case 114:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousConfirmationTitle();
                    break;
                case 115:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousPartySize();
                    break;
                case AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID /* 116 */:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousUpdatePartyTitle();
                    break;
                case 117:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousUpdatePartyDetail();
                    break;
                case 118:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getAnonymousUpdatePartyCta();
                    break;
                case 119:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getConfirmationCancel();
                    break;
                case 120:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getConfirmationDetail();
                    break;
                case 121:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getConfirmationRemove();
                    break;
                case 122:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getConfirmationTitle();
                    break;
                case 123:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getConfirmationTitlePlural();
                    break;
                case 124:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getDetail();
                    break;
                case 125:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getHeader();
                    break;
                case 126:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getKeepGuestsHeader();
                    break;
                case 127:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getLoading();
                    break;
                case 128:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getMainCta();
                    break;
                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                    allGuestsAddedAccessibility = queueDocument.getLeaveQueue().getRemoveGuestsHeader();
                    break;
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getBluetoothCta();
                    break;
                case 131:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getBluetoothDetail();
                    break;
                case 132:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getEmptyCta();
                    break;
                case 133:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getEmptyDetail();
                    break;
                case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getErrorGeneralDetail();
                    break;
                case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getErrorGeneralTitle();
                    break;
                case 136:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getErrorQueueClosed();
                    break;
                case 137:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getErrorQueuePaused();
                    break;
                case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getHeader();
                    break;
                case 139:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getJoinAccessibility();
                    break;
                case 140:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLastUpdatedDateFormat();
                    break;
                case 141:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLoading();
                    break;
                case 142:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLoadingAccessibility();
                    break;
                case 143:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLoadingLastUpdated();
                    break;
                case 144:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLocationCta();
                    break;
                case 145:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getLocationDetail();
                    break;
                case 146:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNoQueuesDetail();
                    break;
                case 147:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getNotificationCta();
                    break;
                case 148:
                    allGuestsAddedAccessibility = queueDocument.getMyLines().getNotificationDetail();
                    break;
                case 149:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getAllSetTitle();
                    break;
                case 150:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getAllSetTitleAccessibility();
                    break;
                case 151:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getFullName();
                    break;
                case 152:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getHeader();
                    break;
                case 153:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getLoading();
                    break;
                case 154:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getMainCta();
                    break;
                case 155:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getReadyDescription();
                    break;
                case 156:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getReadyHeader();
                    break;
                case 157:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getRemoveCta();
                    break;
                case 158:
                    allGuestsAddedAccessibility = queueDocument.getNsf().getRemoveCtaAccessibility();
                    break;
                case 159:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getHeightRestrictions();
                    break;
                case 160:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getInfoLinkText();
                    break;
                case 161:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getInfoLinkUrl();
                    break;
                case 162:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getLocatedAt();
                    break;
                case 163:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getPark();
                    break;
                case 164:
                    allGuestsAddedAccessibility = queueDocument.getNonAttractionEvent().getSubpark();
                    break;
                case 165:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAdmittingGroup();
                    break;
                case 166:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAdmittingGroupBlank();
                    break;
                case 167:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAdmittingGroupRange();
                    break;
                case 168:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAdmittingGroups();
                    break;
                case 169:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAdmittingGroupSingle();
                    break;
                case 170:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getAnonymousNumberOfGuests();
                    break;
                case 171:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getBackupGroup();
                    break;
                case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getBackupGroupStatus();
                    break;
                case 173:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getDescriptionAccessibility();
                    break;
                case 174:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getGetDirectionsCta();
                    break;
                case 175:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getDowntimeAlert();
                    break;
                case 176:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getDowntimeBoarding();
                    break;
                case 177:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getViewEntryCodeCta();
                    break;
                case 178:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getEstimatedWaitRange();
                    break;
                case 179:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getEstimatedWaitSingle();
                    break;
                case 180:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getExperienceAccessibility();
                    break;
                case 181:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getExperienceWithParkAccessibility();
                    break;
                case 182:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getExpired();
                    break;
                case 183:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getFullName();
                    break;
                case 184:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getGroup();
                    break;
                case 185:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getGuestAccessibility();
                    break;
                case 186:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getLoading();
                    break;
                case 187:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getInfoLinkText();
                    break;
                case TsExtractor.TS_PACKET_SIZE /* 188 */:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getInfoLinkUrl();
                    break;
                case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getPnoMessage();
                    break;
                case 190:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getLoadingFailed();
                    break;
                case 191:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getPartyHeader();
                    break;
                case PsExtractor.AUDIO_STREAM /* 192 */:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getPartyHeaderCloseAccessibility();
                    break;
                case 193:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getPartyHeaderOpenAccessibility();
                    break;
                case 194:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getRedeemCta();
                    break;
                case 195:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getReleasedGroupStatus();
                    break;
                case 196:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getRemoveGuest();
                    break;
                case 197:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getReturnAnytime();
                    break;
                case 198:
                    allGuestsAddedAccessibility = queueDocument.getPosition().getReturnBy();
                    break;
                case 199:
                    allGuestsAddedAccessibility = "";
                    break;
                case 200:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getAnonymousPartyName();
                    break;
                case 201:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getAnonymousPartySize();
                    break;
                case 202:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getFullName();
                    break;
                case 203:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getGroup();
                    break;
                case 204:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getGroupAllDay();
                    break;
                case 205:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getHeaderAccessibility();
                    break;
                case 206:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getLoading();
                    break;
                case 207:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getLoadingErrorDetail();
                    break;
                case 208:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getLoadingErrorTitle();
                    break;
                case 209:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getMainCta();
                    break;
                case 210:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getOverviewAccessibility();
                    break;
                case 211:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getReturnAnytime();
                    break;
                case 212:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getReturnBy();
                    break;
                case 213:
                    allGuestsAddedAccessibility = queueDocument.getRedeem().getTicketIndicator();
                    break;
                case 214:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getAlternateCta();
                    break;
                case 215:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getChangePartyCta();
                    break;
                case 216:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getHeader();
                    break;
                case 217:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getHowToEnterTitle();
                    break;
                case 218:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getImportantAccessibility();
                    break;
                case 219:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getIneligibleGuestsHeader();
                    break;
                case 220:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getIneligibleGuestsWarningText();
                    break;
                case 221:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getJoinLoading();
                    break;
                case 222:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getLaunching();
                    break;
                case 223:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getLoading();
                    break;
                case 224:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getMainCta();
                    break;
                case 225:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getMaxPartySizeExceededMessage();
                    break;
                case 226:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getNoEligibleGuestsWarningText();
                    break;
                case 227:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getNoLinkedTicketsOrPasses();
                    break;
                case 228:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getRefreshDetailsMessage();
                    break;
                case 229:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getSelectGuestsWarningText();
                    break;
                case 230:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getUpdated();
                    break;
                case 231:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getUpdateScreenWarningMessage();
                    break;
                case 232:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getUpdateScreenWarningMessageDefault();
                    break;
                case 233:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getUpdateScreenWarningTitle();
                    break;
                case 234:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getVqHeaderTitle();
                    break;
                case 235:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getValidOn();
                    break;
                case 236:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getYourPartyHeader();
                    break;
                case 237:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getYourPartyHeaderAccessibility();
                    break;
                case 238:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getYourPartySizeHeader();
                    break;
                case 239:
                    allGuestsAddedAccessibility = queueDocument.getReviewDetails().getQueueUnavailableMessage();
                    break;
                case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getAdmittingGroup();
                    break;
                case 241:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getAdmittingGroupBlank();
                    break;
                case 242:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getAdmittingGroupRange();
                    break;
                case 243:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getAdmittingGroups();
                    break;
                case 244:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getAdmittingGroupSingle();
                    break;
                case 245:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getDowntimeBoarding();
                    break;
                case 246:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getEnableLocationCta();
                    break;
                case 247:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getEnableLocationDetail();
                    break;
                case 248:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getGuestMustBeAccessibility();
                    break;
                case 249:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getHeightRestrictions();
                    break;
                case 250:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getHowToEnterDetail();
                    break;
                case 251:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getHowToEnterTitle();
                    break;
                case 252:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getImportantAccessibility();
                    break;
                case 253:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getInchesAccessibility();
                    break;
                case 254:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getInchesToReplaceAccessibility();
                    break;
                case 255:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getJoinCta();
                    break;
                case 256:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getLoading();
                    break;
                case TsExtractor.TS_STREAM_TYPE_AIT /* 257 */:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getMyStatusCta();
                    break;
                case 258:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNextQueueAlert();
                    break;
                case 259:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNextQueueAlertOpensAt();
                    break;
                case 260:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNextQueueOpens();
                    break;
                case 261:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNoLocationDetail();
                    break;
                case 262:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNoQueuesDetail();
                    break;
                case 263:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNoQueuesTitle();
                    break;
                case 264:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNotInRegionDetail();
                    break;
                case 265:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getParkTabAccessibilityAndroid();
                    break;
                case 266:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getParkTabSelectedAccessibilityAndroid();
                    break;
                case 267:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getPartyCreationCta();
                    break;
                case 268:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getProjectedWait();
                    break;
                case 269:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getProjectedWaitRange();
                    break;
                case 270:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getProjectedWaitSingle();
                    break;
                case 271:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getQueueUnavailableMessage();
                    break;
                case 272:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getSelectQueueClosedForTheDay();
                    break;
                case 273:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getTitle();
                    break;
                case 274:
                    allGuestsAddedAccessibility = queueDocument.getSelectQueue().getNonOperationalMessage();
                    break;
                case 275:
                    allGuestsAddedAccessibility = queueDocument.getHub().getBgEndColor();
                    break;
                case 276:
                    allGuestsAddedAccessibility = queueDocument.getHub().getBgStartColor();
                    break;
                case 277:
                    allGuestsAddedAccessibility = queueDocument.getHub().getDescription();
                    break;
                case 278:
                    allGuestsAddedAccessibility = queueDocument.getHub().getHeaderColor();
                    break;
                case 279:
                    allGuestsAddedAccessibility = queueDocument.getHub().getInfoLinkText();
                    break;
                case 280:
                    allGuestsAddedAccessibility = queueDocument.getHub().getInfoLinkUrl();
                    break;
                case 281:
                    allGuestsAddedAccessibility = queueDocument.getHub().getMainCta();
                    break;
                case 282:
                    allGuestsAddedAccessibility = queueDocument.getHub().getNoQueuesDetail();
                    break;
                case 283:
                    allGuestsAddedAccessibility = queueDocument.getHub().getLocatedAt();
                    break;
                case 284:
                    allGuestsAddedAccessibility = queueDocument.getHub().getSubpark();
                    break;
                case 285:
                    allGuestsAddedAccessibility = queueDocument.getHub().getThumbIcon();
                    break;
                case 286:
                    allGuestsAddedAccessibility = queueDocument.getHub().getThumbUrl();
                    break;
                case 287:
                    allGuestsAddedAccessibility = queueDocument.getHub().getBackButtonAccessibility();
                    break;
                case 288:
                    allGuestsAddedAccessibility = queueDocument.getTipboard().getGroupDisplay();
                    break;
                case 289:
                    allGuestsAddedAccessibility = queueDocument.getTipboard().getGroupingLinkHub();
                    break;
                case 290:
                    allGuestsAddedAccessibility = queueDocument.getTipboard().getGroupingLinkSingle();
                    break;
                case 291:
                    allGuestsAddedAccessibility = queueDocument.getTipboard().getGroupingLinkMultiple();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (allGuestsAddedAccessibility == null) {
                allGuestsAddedAccessibility = !StringsKt.isBlank(contentId) ? getString(type, "", shouldDecodeHtml) : "";
            }
            if (shouldDecodeHtml) {
                allGuestsAddedAccessibility = b.b(allGuestsAddedAccessibility, 0, (Html.ImageGetter) null, (Html.TagHandler) null).toString();
            }
            if (allGuestsAddedAccessibility != null) {
                return allGuestsAddedAccessibility;
            }
        }
        return "";
    }

    @NotNull
    public final String getTitleForConflict(@NotNull String conflictType, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        String title = getConflictData(conflictType, queue.getContentId()).getTitle();
        return title == null ? "" : title;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getUrl(@NotNull VQUrlType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        String apiBaseUrl;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        VirtualQueueDocument queueDocument = getQueueDocument(contentId);
        if (queueDocument != null) {
            switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
                case 1:
                    apiBaseUrl = queueDocument.getCommon().getApiBaseUrl();
                    break;
                case 2:
                    apiBaseUrl = queueDocument.getCommon().getBaseAssetPath();
                    break;
                case 3:
                    apiBaseUrl = queueDocument.getCommon().getLoadingAnimUrl();
                    break;
                case 4:
                    apiBaseUrl = queueDocument.getDashboard().getCtaDeeplinkURL();
                    break;
                case 5:
                    apiBaseUrl = queueDocument.getDashboard().getPrimaryCtaDeeplinkURL();
                    break;
                case 6:
                    apiBaseUrl = queueDocument.getDashboard().getSecondaryCtaDeeplinkURL();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (apiBaseUrl == null) {
                apiBaseUrl = !StringsKt.isBlank(contentId) ? getUrl(type, "") : "";
            }
            if (apiBaseUrl != null) {
                return apiBaseUrl;
            }
        }
        return "";
    }

    @NotNull
    public final String localizeContentId(@NotNull String contentId) {
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        if (StringsKt.isBlank(contentId)) {
            return contentId;
        }
        String string = this.disneyLocale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("\\.[a-z]{2}_[a-z]{2}\\.").replace(contentId, "." + lowerCase + ".");
    }

    public final void refreshDocuments(@NotNull List<String> contentIds) {
        Intrinsics.checkNotNullParameter(contentIds, "contentIds");
        Iterator<T> it = contentIds.iterator();
        while (it.hasNext()) {
            loadDocument(localizeContentId((String) it.next()));
        }
        loadDocument(defaultQueueContentId());
    }

    private final ImageUrlData.ImageDensity getDensity(float density) {
        double d = density;
        if (d < 1.5d) {
            return ImageUrlData.ImageDensity.MDPI;
        }
        if (d < 2.0d) {
            return ImageUrlData.ImageDensity.HDPI;
        }
        if (d < 3.0d) {
            return ImageUrlData.ImageDensity.XHDPI;
        }
        return d < 4.0d ? ImageUrlData.ImageDensity.XXHDPI : ImageUrlData.ImageDensity.XXXHDPI;
    }

    public static /* synthetic */ String getString$default(VirtualQueueThemer virtualQueueThemer, VQStringType vQStringType, Map map, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            z = true;
        }
        return virtualQueueThemer.getString(vQStringType, map, str, z);
    }

    @NotNull
    public final String getImageUrl(@Nullable ImageUrlData imageUrlData) {
        String strUrl;
        return (imageUrlData == null || (strUrl = imageUrlData.url(this.density)) == null) ? "" : strUrl;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getString(@NotNull VQStringType type, @NotNull Map<String, ? extends Object> replacements, @NotNull String contentId, boolean shouldDecodeHtml) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
        return INSTANCE.replaceTokens(getString(type, contentId, shouldDecodeHtml), replacements);
    }
}
