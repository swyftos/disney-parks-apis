package com.disney.wdpro.my_plans_ui.decorator;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDTO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.viewholder.NonStandardFastPassItemViewHolder;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.support.util.g;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b)\u0010*J1\u0010-\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020&2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0019H\u0007¢\u0006\u0004\b2\u00103J/\u00105\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b9\u0010:JK\u0010>\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010;2\u0006\u0010\u0007\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b@\u0010AJ\u001d\u0010E\u001a\u00020\n2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001b¢\u0006\u0004\bE\u0010FJ-\u0010I\u001a\u00020\u00142\u0006\u0010H\u001a\u00020G2\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bI\u0010JJ\u001f\u0010N\u001a\u00020\u00142\b\u0010K\u001a\u0004\u0018\u00010\n2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/decorator/AdapterUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "kind", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "cardConfig", "", "getEntitlementHeader", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;)Ljava/lang/String;", "Landroid/widget/TextView;", "tv", "Lcom/disney/wdpro/my_plans_ui/model/UIFastPassItem;", "item", "config", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "", "enableDetailText", "(Landroid/widget/TextView;Lcom/disney/wdpro/my_plans_ui/model/UIFastPassItem;Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "getLineEntitlementDetailText", "(Landroid/content/Context;Lcom/disney/wdpro/my_plans_ui/model/UIFastPassItem;Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "", "hasMultipleExperiences", "", "getAvatarRadius", "(Z)I", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "animatedImageView", "Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;", "uiItem", "setLineEntitlementAvatar", "(Lcom/disney/wdpro/support/views/AnimatedImageView;Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;)V", "getLineEntitlementCardConfig", "(Lcom/disney/wdpro/my_plans_ui/model/UIFastPassItem;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;", "getParkPassConfig", "(Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "getParkPassDateLabel", "(Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "time", "getParkPassDateLabelValue", "(Landroid/content/Context;Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "enforceVersionCheck", "getPearlOverrideHeaderValue", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/commons/utils/a;Z)Z", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "getFastPassDateValue", "(Landroid/content/Context;Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "getLineEntitlementDateLabel", "(Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Lcom/disney/wdpro/service/business/DestinationCode;)I", "Ljava/util/Date;", "startDateParam", "endDateParam", "getLineEntitlementDateValue", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Ljava/util/Date;Ljava/util/Date;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "getLineEntitlementCountLabel", "(Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;)I", "Landroid/content/res/Resources;", "resources", "count", "getCountValue", "(Landroid/content/res/Resources;I)Ljava/lang/String;", "Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;", "holder", "updateTextForMultipleExperiences", "(Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "iconUrl", "Landroid/widget/ImageView;", "imageView", "displayDScribeHeaderIcon", "(Ljava/lang/String;Landroid/widget/ImageView;)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdapterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterUtils.kt\ncom/disney/wdpro/my_plans_ui/decorator/AdapterUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,358:1\n1#2:359\n1761#3,3:360\n*S KotlinDebug\n*F\n+ 1 AdapterUtils.kt\ncom/disney/wdpro/my_plans_ui/decorator/AdapterUtils\n*L\n240#1:360,3\n*E\n"})
public final class AdapterUtils {

    @NotNull
    public static final AdapterUtils INSTANCE = new AdapterUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[LineEntitlementKind.values().length];
            try {
                iArr[LineEntitlementKind.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineEntitlementKind.LRT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineEntitlementKind.RDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineEntitlementKind.RHB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineEntitlementKind.STANDARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineEntitlementKind.FLEX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LineEntitlementKind.FDS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LineEntitlementKind.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LineEntitlementKind.PARK_PASS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UIParkPassItem.Slot.values().length];
            try {
                iArr2[UIParkPassItem.Slot.FROM_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[UIParkPassItem.Slot.TO_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[UIParkPassItem.Slot.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[UIParkPassItem.Slot.DAILY.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DestinationCode.values().length];
            try {
                iArr3[DestinationCode.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private AdapterUtils() {
    }

    @JvmStatic
    public static final void enableDetailText(@NotNull TextView tv, @NotNull UIFastPassItem item, @Nullable CardConfig config, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Context context = tv.getContext();
        LineEntitlementKind kind = item.getKind();
        int i = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            tv.setVisibility(8);
            return;
        }
        AdapterUtils adapterUtils = INSTANCE;
        Intrinsics.checkNotNull(context);
        String lineEntitlementDetailText = adapterUtils.getLineEntitlementDetailText(context, item, config, myPlansRepository);
        if (lineEntitlementDetailText != null) {
            tv.setVisibility(0);
            tv.setText(lineEntitlementDetailText);
        }
    }

    @JvmStatic
    public static final int getAvatarRadius(boolean hasMultipleExperiences) {
        return hasMultipleExperiences ? R.dimen.no_dimen : R.dimen.card_image_corner_radius;
    }

    @JvmStatic
    @NotNull
    public static final String getEntitlementHeader(@NotNull Context context, @NotNull LineEntitlementKind kind, @Nullable CardConfig cardConfig) {
        String header;
        String header2;
        String header3;
        String header4;
        String header5;
        String header6;
        String header7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                if (cardConfig != null && (header = cardConfig.getHeader()) != null) {
                    return header;
                }
                String string = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                if (cardConfig != null && (header2 = cardConfig.getHeader()) != null) {
                    return header2;
                }
                String string2 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                if (cardConfig != null && (header3 = cardConfig.getHeader()) != null) {
                    return header3;
                }
                String string3 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
            case 5:
                if (cardConfig != null && (header4 = cardConfig.getHeader()) != null) {
                    return header4;
                }
                String string4 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 6:
                if (cardConfig != null && (header5 = cardConfig.getHeader()) != null) {
                    return header5;
                }
                String string5 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 7:
                if (cardConfig != null && (header6 = cardConfig.getHeader()) != null) {
                    return header6;
                }
                String string6 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 8:
                if (cardConfig != null && (header7 = cardConfig.getHeader()) != null) {
                    return header7;
                }
                String string7 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            default:
                String string8 = context.getString(R.string.empty_string);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
        }
    }

    @Deprecated(message = "We keep this one just in case of edge cases but is no longer supported")
    @JvmStatic
    @NotNull
    public static final String getFastPassDateValue(@NotNull Context context, @NotNull UIItineraryItem item, @NotNull x time, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        String str = time.C().format(item.getStartDate());
        String str2 = item.getEndDate() != null ? time.C().format(item.getEndDate()) : null;
        if (str2 == null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String stringFormatted = myPlansRepository.getStringFormatted(context.getString(R.string.resort_schedule_times), new Object[]{str, str2});
        Intrinsics.checkNotNullExpressionValue(stringFormatted, "getStringFormatted(...)");
        return stringFormatted;
    }

    @JvmStatic
    @Nullable
    public static final CardConfig getLineEntitlementCardConfig(@NotNull UIFastPassItem item, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        LineEntitlementKind kind = item.getKind();
        int i = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return myPlansRepository.getDASCardConfig();
        }
        if (i != 2) {
            return i != 3 ? myPlansRepository.getFastPassNonStdCardConfig() : myPlansRepository.getRDSCardConfig();
        }
        return myPlansRepository.getLrtCardConfig();
    }

    @JvmStatic
    public static final int getLineEntitlementCountLabel(@NotNull LineEntitlementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return WhenMappings.$EnumSwitchMapping$0[kind.ordinal()] == 9 ? R.string.my_plans_park_pass_for : R.string.my_plans_line_entitlement_for;
    }

    @JvmStatic
    public static final int getLineEntitlementDateLabel(@NotNull LineEntitlementKind kind, @Nullable DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return R.string.my_plans_das_return_at;
        }
        if (i == 2) {
            return (destinationCode != null ? WhenMappings.$EnumSwitchMapping$2[destinationCode.ordinal()] : -1) == 1 ? R.string.itinerary_lrt_arrive_between_time_label : R.string.itinerary_lrt_return_at_time_label;
        }
        if (i != 3) {
            return (i == 5 || i == 6 || i == 7 || i == 9) ? R.string.itinerary_flex_entitlement_date_label : R.string.my_plans_das_return_at;
        }
        return (destinationCode != null ? WhenMappings.$EnumSwitchMapping$2[destinationCode.ordinal()] : -1) == 1 ? R.string.itinerary_rds_arrive_between_time_label : R.string.itinerary_rds_return_at_time_label;
    }

    @JvmStatic
    @NotNull
    public static final String getLineEntitlementDateValue(@NotNull Context context, @NotNull x time, @NotNull Date startDateParam, @Nullable Date endDateParam, @NotNull LineEntitlementKind kind, @Nullable DestinationCode destinationCode, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(startDateParam, "startDateParam");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        String stringFormatted = time.C().format(startDateParam);
        String str = endDateParam != null ? time.C().format(endDateParam) : null;
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            Intrinsics.checkNotNull(stringFormatted);
            return stringFormatted;
        }
        if (i == 2) {
            if ((destinationCode != null ? WhenMappings.$EnumSwitchMapping$2[destinationCode.ordinal()] : -1) == 1 && str != null) {
                stringFormatted = myPlansRepository.getStringFormatted(context.getString(R.string.resort_schedule_times), new Object[]{stringFormatted, str});
            }
            Intrinsics.checkNotNull(stringFormatted);
            return stringFormatted;
        }
        if (i == 3) {
            if ((destinationCode != null ? WhenMappings.$EnumSwitchMapping$2[destinationCode.ordinal()] : -1) == 1 && str != null) {
                stringFormatted = myPlansRepository.getStringFormatted(context.getString(R.string.resort_schedule_times), new Object[]{stringFormatted, str});
            }
            Intrinsics.checkNotNull(stringFormatted);
            return stringFormatted;
        }
        if (i != 5 && i != 6 && i != 7) {
            Intrinsics.checkNotNull(stringFormatted);
            return stringFormatted;
        }
        if (str != null) {
            stringFormatted = myPlansRepository.getStringFormatted(context.getString(R.string.resort_schedule_times), new Object[]{stringFormatted, str});
        }
        Intrinsics.checkNotNull(stringFormatted);
        return stringFormatted;
    }

    private final String getLineEntitlementDetailText(Context context, UIFastPassItem item, CardConfig config, MyPlansRepository myPlansRepository) {
        String string;
        LineEntitlementKind kind = item.getKind();
        int i = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    string = null;
                } else if (config == null || (string = config.getDetailText()) == null) {
                    string = myPlansRepository.getString(context.getString(R.string.my_plans_rds_detail_text));
                }
            } else if (config == null || (string = config.getDetailText()) == null) {
                string = myPlansRepository.getString(context.getString(R.string.my_plans_lrt_detail_text));
            }
        } else if (config == null || (string = config.getDetailText()) == null) {
            string = context.getString(R.string.my_plans_das_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (string != null) {
            LineEntitlementKind kind2 = item.getKind();
            Intrinsics.checkNotNullExpressionValue(kind2, "getKind(...)");
            if (!StringsKt.equals(string, getEntitlementHeader(context, kind2, config), true)) {
                return string;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final CardConfig getParkPassConfig(@NotNull UIParkPassItem item, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        UIParkPassItem.Slot slotFindSlotForValue = UIParkPassItem.Slot.findSlotForValue(item.getSlot());
        int i = slotFindSlotForValue == null ? -1 : WhenMappings.$EnumSwitchMapping$1[slotFindSlotForValue.ordinal()];
        if (i == 1) {
            return myPlansRepository.getParkPassFromOpenCardConfig();
        }
        if (i != 2) {
            return i != 3 ? myPlansRepository.getParkPassCardConfig() : myPlansRepository.getParkPassOtherCardConfig();
        }
        return myPlansRepository.getParkPassToCloseCardConfig();
    }

    @JvmStatic
    @Nullable
    public static final String getParkPassDateLabel(@NotNull UIParkPassItem item, @NotNull MyPlansRepository myPlansRepository) {
        CardConfig parkPassConfig;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        if (item.getStartDate() == null || item.getEndDate() == null || (parkPassConfig = getParkPassConfig(item, myPlansRepository)) == null) {
            return null;
        }
        return parkPassConfig.getDateLabel();
    }

    @JvmStatic
    @Nullable
    public static final String getParkPassDateLabelValue(@NotNull Context context, @NotNull UIParkPassItem item, @NotNull x time, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        if (item.getStartDate() == null || item.getEndDate() == null) {
            return null;
        }
        String str = time.C().format(item.getStartDate());
        String str2 = time.C().format(item.getEndDate());
        UIParkPassItem.Slot slotFindSlotForValue = UIParkPassItem.Slot.findSlotForValue(item.getSlot());
        int i = slotFindSlotForValue == null ? -1 : WhenMappings.$EnumSwitchMapping$1[slotFindSlotForValue.ordinal()];
        if (i == 2) {
            return str;
        }
        if (i != 3) {
            return null;
        }
        String string = myPlansRepository.getString(context.getString(R.string.resort_schedule_times));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(string);
        String str3 = String.format(string, Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    @JvmStatic
    public static final boolean getPearlOverrideHeaderValue(@Nullable MyPlansRepository myPlansRepository, @NotNull a appVersionUtils, boolean enforceVersionCheck) {
        List headersByItineraryOverrideHeaderType;
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        if (myPlansRepository == null || (headersByItineraryOverrideHeaderType = myPlansRepository.getHeadersByItineraryOverrideHeaderType(CBMyPlansDAO.OverrideHeaderType.PEARL)) == null) {
            return false;
        }
        List<MyPlansDTO.HeaderDTO> list = headersByItineraryOverrideHeaderType;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (MyPlansDTO.HeaderDTO headerDTO : list) {
            if (headerDTO.getValue() != null && Boolean.parseBoolean(headerDTO.getValue()) && (!enforceVersionCheck || appVersionUtils.c(headerDTO.getMinAppVersion(), (String) null))) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void setLineEntitlementAvatar(@NotNull AnimatedImageView animatedImageView, @NotNull UINonStandardFastPassItem uiItem) {
        Intrinsics.checkNotNullParameter(animatedImageView, "animatedImageView");
        Intrinsics.checkNotNullParameter(uiItem, "uiItem");
        if (uiItem.getKind() == LineEntitlementKind.RDS || uiItem.getKind() == LineEntitlementKind.LRT) {
            if (uiItem.hasMultipleExperiences()) {
                Picasso.get().load(R.drawable.dlr_fp_non_standard).placeholder(R.drawable.itinerary_placeholder_square).transform(new g()).into(animatedImageView.getStaticImageView());
                return;
            } else {
                Picasso.get().load(uiItem.getAvatarURL()).placeholder(R.drawable.itinerary_placeholder_square).transform(new g()).error(R.drawable.dlr_fp_non_standard).into(animatedImageView.getStaticImageView());
                return;
            }
        }
        if (uiItem.isDAS() || !(uiItem.hasMultipleExperiences() || y.b(uiItem.getReservationType()))) {
            Picasso.get().load(uiItem.getAvatarURL()).placeholder(R.drawable.itinerary_placeholder_square).transform(new g()).into(animatedImageView.getStaticImageView());
        } else {
            Picasso.get().load(R.drawable.dlr_fp_non_standard).placeholder(R.drawable.itinerary_placeholder_square).transform(new g()).into(animatedImageView.getStaticImageView());
        }
    }

    public final void displayDScribeHeaderIcon(@Nullable String iconUrl, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Picasso.get().load(iconUrl).placeholder(R.drawable.my_plans_ic_disney).into(imageView);
    }

    @NotNull
    public final String getCountValue(@NotNull Resources resources, int count) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String quantityString = resources.getQuantityString(R.plurals.number_of_guests, count, Integer.valueOf(count));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public final void updateTextForMultipleExperiences(@NotNull NonStandardFastPassItemViewHolder holder, @NotNull UINonStandardFastPassItem item, @NotNull Context context, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        if (item.hasMultipleExperiences()) {
            holder.itineraryName.setText(myPlansRepository.getString(context.getString(R.string.itinerary_non_standard_multiple_experiences)));
            holder.itineraryLand.setVisibility(8);
            if (item.hasMultipleParks()) {
                holder.itineraryPark.setText(myPlansRepository.getString(context.getString(R.string.itinerary_non_standard_multiple_locations)));
            }
        }
    }
}
