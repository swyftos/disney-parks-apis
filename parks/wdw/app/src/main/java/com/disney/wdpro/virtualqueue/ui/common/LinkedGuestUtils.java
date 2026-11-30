package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuestType;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.b0;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import java.util.Comparator;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 22\u00020\u0001:\u00012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J/\u0010$\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b&\u0010\u000eJ\u001d\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b'\u0010\u000eJ\u001d\u0010(\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b(\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00100\u001a\n /*\u0004\u0018\u00010.0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guest", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "", "shortNameDlr", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)Ljava/lang/String;", "", "isIdAccessible", "fullNameDlr", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;ZLcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)Ljava/lang/String;", "shortNameWdw", "fullNameWdw", TtmlNode.ATTR_ID, "accessible", "formatId", "(Ljava/lang/String;Z)Ljava/lang/String;", "makeIdAccessible", "(Ljava/lang/String;)Ljava/lang/String;", "avatarUrl", "Landroid/widget/ImageView;", "imageView", "", "loadAvatar", "(Ljava/lang/String;Landroid/widget/ImageView;)V", "Landroid/view/View;", "view", "isAnonymous", "setGuestImage", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;Landroid/view/View;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Z)V", "displayNameFull", "displayName", "accessibilityName", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "", "wdwDefaultAvatarId", "I", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "wdwDefaultAvatar", "Landroid/graphics/Bitmap;", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class LinkedGuestUtils {

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final Bitmap wdwDefaultAvatar;
    private final int wdwDefaultAvatarId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils$Companion;", "", "<init>", "()V", "getSortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getSortComparator$lambda$0(LinkedGuest linkedGuest, LinkedGuest linkedGuest2) {
            b0 b0VarF = b0.k().i(linkedGuest.isGuestPass(), linkedGuest2.isGuestPass()).f(linkedGuest.getMepSerialNumber(), linkedGuest2.getMepSerialNumber());
            String lastName = linkedGuest.getLastName();
            Locale locale = Locale.ROOT;
            String lowerCase = lastName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = linkedGuest2.getLastName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            b0 b0VarF2 = b0VarF.f(lowerCase, lowerCase2);
            String lowerCase3 = linkedGuest.getFirstName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String lowerCase4 = linkedGuest2.getFirstName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            b0 b0VarF3 = b0VarF2.f(lowerCase3, lowerCase4).f(linkedGuest.getSuffix(), linkedGuest2.getSuffix()).f(linkedGuest.guestIdLast4(), linkedGuest2.guestIdLast4());
            LinkedGuestType type = linkedGuest.getType();
            LinkedGuestType linkedGuestType = LinkedGuestType.PASS;
            b0 b0VarI = b0VarF3.i(type == linkedGuestType, linkedGuest2.getType() == linkedGuestType);
            LinkedGuestType type2 = linkedGuest.getType();
            LinkedGuestType linkedGuestType2 = LinkedGuestType.TICKET;
            b0 b0VarI2 = b0VarI.i(type2 == linkedGuestType2, linkedGuest2.getType() == linkedGuestType2);
            LinkedGuestType type3 = linkedGuest.getType();
            LinkedGuestType linkedGuestType3 = LinkedGuestType.SPECIAL_EVENT;
            return b0VarI2.i(type3 == linkedGuestType3, linkedGuest2.getType() == linkedGuestType3).j();
        }

        @NotNull
        public final Comparator<LinkedGuest> getSortComparator() {
            return new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.common.h
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return LinkedGuestUtils.Companion.getSortComparator$lambda$0((LinkedGuest) obj, (LinkedGuest) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkedGuestType.values().length];
            try {
                iArr[LinkedGuestType.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkedGuestType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkedGuestType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LinkedGuestType.TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LinkedGuestUtils(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.context = context;
        this.parkAppConfiguration = nVar;
        int i = R.drawable.vq_mdx_default_avatar;
        this.wdwDefaultAvatarId = i;
        this.wdwDefaultAvatar = BitmapFactoryInstrumentation.decodeResource(context.getResources(), i);
    }

    private final String formatId(String id, boolean accessible) {
        return accessible ? makeIdAccessible(id) : id;
    }

    private final String fullNameDlr(LinkedGuest guest, boolean isIdAccessible, VirtualQueueThemer vqThemer) {
        return shortNameDlr(guest, vqThemer) + VirtualQueueConstants.SPACE + formatId(guest.guestIdLast4(), isIdAccessible);
    }

    private final String fullNameWdw(LinkedGuest guest, boolean isIdAccessible, VirtualQueueThemer vqThemer) {
        if (!guest.getIsPrimaryGuest()) {
            return shortNameWdw(guest, isIdAccessible, vqThemer);
        }
        return shortNameWdw(guest, isIdAccessible, vqThemer) + VirtualQueueConstants.SPACE + VirtualQueueThemer.getString$default(vqThemer, VQStringType.CommonVirtualQueueIsMe, null, false, 6, null);
    }

    private final void loadAvatar(String avatarUrl, ImageView imageView) {
        if (avatarUrl.length() <= 0) {
            avatarUrl = null;
        }
        Picasso.get().load(avatarUrl).noFade().transform(new PicassoUtils.CircleTransform()).placeholder(new com.disney.wdpro.support.widget.l(this.wdwDefaultAvatar)).into(imageView);
    }

    private final String makeIdAccessible(String id) {
        if (id.length() <= 0) {
            return "";
        }
        char[] charArray = id.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return ArraysKt.joinToString$default(charArray, VirtualQueueConstants.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void setGuestImage$default(LinkedGuestUtils linkedGuestUtils, LinkedGuest linkedGuest, View view, VirtualQueueThemer virtualQueueThemer, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setGuestImage");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        linkedGuestUtils.setGuestImage(linkedGuest, view, virtualQueueThemer, z);
    }

    private final String shortNameDlr(LinkedGuest guest, VirtualQueueThemer vqThemer) {
        return (StringsKt.isBlank(guest.getFirstName()) && StringsKt.isBlank(guest.getLastName())) ? VirtualQueueThemer.getString$default(vqThemer, VQStringType.CommonIdEndingInAccessibility, null, false, 6, null) : ArraysKt.joinToString$default(new String[]{guest.getFirstName(), guest.getLastName(), guest.getSuffix()}, VirtualQueueConstants.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String shortNameWdw(LinkedGuest guest, boolean isIdAccessible, VirtualQueueThemer vqThemer) {
        if (guest.isGuestPass()) {
            return VirtualQueueThemer.getString$default(vqThemer, VQStringType.CommonGuestPassAccessibility, null, false, 6, null) + VirtualQueueConstants.SPACE + formatId(guest.getMepSerialNumber(), isIdAccessible);
        }
        if (guest.getSuffix().length() <= 0) {
            return guest.getFirstName() + VirtualQueueConstants.SPACE + guest.getLastName();
        }
        return guest.getFirstName() + VirtualQueueConstants.SPACE + guest.getLastName() + VirtualQueueConstants.SPACE + guest.getSuffix();
    }

    @NotNull
    public final String accessibilityName(@NotNull LinkedGuest guest, @NotNull VirtualQueueThemer vqThemer) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            return fullNameDlr(guest, true, vqThemer);
        }
        return Intrinsics.areEqual(strH, VirtualQueueConstants.WDW) ? fullNameWdw(guest, true, vqThemer) : "";
    }

    @NotNull
    public final String displayName(@NotNull LinkedGuest guest, @NotNull VirtualQueueThemer vqThemer) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            return shortNameDlr(guest, vqThemer);
        }
        return Intrinsics.areEqual(strH, VirtualQueueConstants.WDW) ? shortNameWdw(guest, false, vqThemer) : "";
    }

    @NotNull
    public final String displayNameFull(@NotNull LinkedGuest guest, @NotNull VirtualQueueThemer vqThemer) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            return fullNameDlr(guest, false, vqThemer);
        }
        return Intrinsics.areEqual(strH, VirtualQueueConstants.WDW) ? fullNameWdw(guest, false, vqThemer) : "";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setGuestImage(@NotNull LinkedGuest guest, @NotNull View view, @NotNull VirtualQueueThemer vqThemer, boolean isAnonymous) throws NoWhenBranchMatchedException {
        VQIconType vQIconType;
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        View viewFindViewById = view.findViewById(R.id.guestPeptasiaIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.guestIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        if (!Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR) || isAnonymous) {
            if (!guest.isGuestPass()) {
                textView.setVisibility(8);
                imageView.setVisibility(0);
                loadAvatar(guest.getAvatarImageUrl(), imageView);
                return;
            }
            textView.setVisibility(0);
            imageView.setVisibility(8);
            textView.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, VQIconType.CreatePartyGuestPassIcon, null, 2, null));
            textView.setTextSize(0, this.context.getResources().getDimension(R.dimen.vq_font_ticket_icons_wdw));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = this.context.getResources().getDimensionPixelSize(R.dimen.vq_avatar_width);
            layoutParams.height = this.context.getResources().getDimensionPixelSize(R.dimen.vq_avatar_height);
            textView.setLayoutParams(layoutParams);
            return;
        }
        textView.setVisibility(0);
        imageView.setVisibility(8);
        int i = WhenMappings.$EnumSwitchMapping$0[guest.getType().ordinal()];
        if (i == 1) {
            vQIconType = VQIconType.CreatePartyParkingIcon;
        } else if (i == 2) {
            vQIconType = VQIconType.CreatePartyPassIcon;
        } else if (i == 3) {
            vQIconType = VQIconType.CreatePartySpecialEventIcon;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            vQIconType = VQIconType.CreatePartyTicketIcon;
        }
        textView.setText(VirtualQueueThemer.getPeptasiaIcon$default(vqThemer, vQIconType, null, 2, null));
    }
}
