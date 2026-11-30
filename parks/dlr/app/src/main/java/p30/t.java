package p30;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.checklist.dao.CheckboxIconDto;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.util.v;
import com.disney.wdpro.support.views.f0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lp30/m;", "Landroid/content/Context;", "context", "", "defaultPeptasiaIconResId", "", "defaultBackgroundColor", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "b", "(Lp30/m;Landroid/content/Context;ILjava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;", "title", "Lcom/disney/wdpro/support/views/f0;", "a", "(Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/views/f0;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUiDto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiDto.kt\ncom/disney/wdpro/park/checklist/dao/UiDtoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class t {
    @Nullable
    public static final f0 a(@NotNull CheckboxIconDto checkboxIconDto, @NotNull Context context, @Nullable String str) {
        String hexCharacter;
        String strC;
        String str2;
        Intrinsics.checkNotNullParameter(checkboxIconDto, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        IconDTO primaryIcon = checkboxIconDto.getPrimaryIcon();
        if (primaryIcon == null || (hexCharacter = primaryIcon.getHexCharacter()) == null || (strC = com.disney.wdpro.support.util.o.c(hexCharacter, (String) null, 1, (Object) null)) == null) {
            return null;
        }
        String accessibility = checkboxIconDto.getAccessibility();
        if (accessibility != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format(accessibility, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            str2 = str3;
        } else {
            str2 = null;
        }
        Integer numValueOf = Integer.valueOf(ColorUI.getColor$default(new ColorUI(checkboxIconDto.getPrimaryIcon().getIconColor()), context, 0, 2, (Object) null));
        IconDTO background = checkboxIconDto.getBackground();
        String strC2 = com.disney.wdpro.support.util.o.c(background != null ? background.getHexCharacter() : null, (String) null, 1, (Object) null);
        IconDTO background2 = checkboxIconDto.getBackground();
        return new f0(strC, numValueOf, strC2, Integer.valueOf(ColorUI.getColor$default(new ColorUI(background2 != null ? background2.getIconColor() : null), context, 0, 2, (Object) null)), str2);
    }

    @Nullable
    public static final ImageDefinition b(@Nullable MediaOptions mediaOptions, @NotNull Context context, int i, @NotNull String str) {
        String hexCharacter;
        String iconColor;
        String strColor;
        ItemDTO placeholder;
        ItemDTO placeholder2;
        IconDTO icon;
        ItemDTO placeholder3;
        IconDTO icon2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "defaultBackgroundColor");
        if (mediaOptions == null) {
            return null;
        }
        v vVar = new v();
        ImageDTO image = mediaOptions.getImage();
        ImageType imageTypeB = vVar.b(image != null ? image.getType() : null);
        ImageDTO image2 = mediaOptions.getImage();
        String src = image2 != null ? image2.getSrc() : null;
        ImageDTO image3 = mediaOptions.getImage();
        if (image3 == null || (placeholder3 = image3.getPlaceholder()) == null || (icon2 = placeholder3.getIcon()) == null || (hexCharacter = icon2.getHexCharacter()) == null) {
            IconDTO icon3 = mediaOptions.getIcon();
            if (icon3 != null) {
                hexCharacter = icon3.getHexCharacter();
            } else {
                hexCharacter = null;
            }
        }
        String strQ = com.disney.wdpro.support.util.k.q(hexCharacter, context, i);
        ImageDTO image4 = mediaOptions.getImage();
        if (image4 == null || (placeholder2 = image4.getPlaceholder()) == null || (icon = placeholder2.getIcon()) == null || (iconColor = icon.getIconColor()) == null) {
            IconDTO icon4 = mediaOptions.getIcon();
            iconColor = icon4 != null ? icon4.getIconColor() : null;
        }
        ColorUI colorUIJ = com.disney.wdpro.support.util.k.j(iconColor);
        String strColor2 = colorUIJ != null ? colorUIJ.color("000000") : null;
        ImageDTO image5 = mediaOptions.getImage();
        ColorUI colorUIJ2 = com.disney.wdpro.support.util.k.j((image5 == null || (placeholder = image5.getPlaceholder()) == null) ? null : placeholder.getBackgroundColor());
        String str2 = (colorUIJ2 == null || (strColor = colorUIJ2.color(str)) == null) ? str : strColor;
        ImageDTO image6 = mediaOptions.getImage();
        return new ImageDefinition(src, imageTypeB, strQ, (Integer) null, strColor2, str2, (Integer) null, image6 != null ? image6.getAccessibility() : null, (String) null, 0, (Bitmap) null, (String) null, 3912, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ImageDefinition c(MediaOptions mediaOptions, Context context, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = a7.icon_view_gallery;
        }
        if ((i2 & 4) != 0) {
            str = "00000000";
        }
        return b(mediaOptions, context, i, str);
    }
}
