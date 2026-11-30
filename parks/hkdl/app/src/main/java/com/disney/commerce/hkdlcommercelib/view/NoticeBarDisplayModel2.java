package com.disney.commerce.hkdlcommercelib.view;

import android.graphics.drawable.Drawable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import j70.f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\bL\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\b\u0003\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0003\u0010\u0018\u001a\u00020\f\u0012\b\b\u0003\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0003\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f\u0012\b\b\u0002\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u000fHÆ\u0003J\t\u0010I\u001a\u00020\u0011HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\t\u0010N\u001a\u00020\fHÆ\u0003J\t\u0010O\u001a\u00020\fHÆ\u0003J\t\u0010P\u001a\u00020\fHÆ\u0003J\t\u0010Q\u001a\u00020\fHÆ\u0003J\t\u0010R\u001a\u00020\fHÆ\u0003J\t\u0010S\u001a\u00020\fHÆ\u0003J\t\u0010T\u001a\u00020\fHÆ\u0003J\t\u0010U\u001a\u00020\fHÆ\u0003J\t\u0010V\u001a\u00020\fHÆ\u0003J\u0096\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0003\u0010\u0018\u001a\u00020\f2\b\b\u0003\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0003\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010XJ\u0013\u0010Y\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010[\u001a\u00020\fHÖ\u0001J\t\u0010\\\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010,\u001a\u0004\b4\u0010+R\u0011\u0010\u0016\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0011\u0010\u0018\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u00106R\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b;\u00106R\u0011\u0010\u001c\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b<\u00106R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b=\u00106R\u0011\u0010\u001e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b>\u00106¨\u0006]"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "containerContentDescriptionValue", "titleContentDescriptionValue", "showMoreContentDescriptionValue", "showLessContentDescriptionValue", "descriptionContentDescriptionValue", "icon", "Landroid/graphics/drawable/Drawable;", "iconBackgroundColorRes", C4Constants.LogDomain.DEFAULT, "iconContentDescriptionValue", "title", C4Constants.LogDomain.DEFAULT, "isDescriptionVisible", C4Constants.LogDomain.DEFAULT, "description", "showMoreText", "showLessText", "backgroundColorRes", "titleFontSizeRes", "titleFontColorRes", "titleFontTypeRes", "descriptionFontSizeRes", "descriptionFontColorRes", "descriptionFontTypeRes", "showTextFontColorRes", "showTextFontSizeRes", "showTextFontTypeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/CharSequence;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIII)V", "getId", "()Ljava/lang/String;", "getContainerContentDescriptionValue", "getTitleContentDescriptionValue", "getShowMoreContentDescriptionValue", "getShowLessContentDescriptionValue", "getDescriptionContentDescriptionValue", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getIconBackgroundColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconContentDescriptionValue", "getTitle", "()Ljava/lang/CharSequence;", "()Z", "getDescription", "getShowMoreText", "getShowLessText", "getBackgroundColorRes", "getTitleFontSizeRes", "()I", "getTitleFontColorRes", "getTitleFontTypeRes", "getDescriptionFontSizeRes", "getDescriptionFontColorRes", "getDescriptionFontTypeRes", "getShowTextFontColorRes", "getShowTextFontSizeRes", "getShowTextFontTypeRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/CharSequence;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIII)Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NoticeBarDisplayModel2 {
    public static final int $stable = 8;
    private final Integer backgroundColorRes;
    private final String containerContentDescriptionValue;
    private final CharSequence description;
    private final String descriptionContentDescriptionValue;
    private final int descriptionFontColorRes;
    private final int descriptionFontSizeRes;
    private final int descriptionFontTypeRes;
    private final Drawable icon;
    private final Integer iconBackgroundColorRes;
    private final String iconContentDescriptionValue;
    private final String id;
    private final boolean isDescriptionVisible;
    private final String showLessContentDescriptionValue;
    private final CharSequence showLessText;
    private final String showMoreContentDescriptionValue;
    private final CharSequence showMoreText;
    private final int showTextFontColorRes;
    private final int showTextFontSizeRes;
    private final int showTextFontTypeRes;
    private final CharSequence title;
    private final String titleContentDescriptionValue;
    private final int titleFontColorRes;
    private final int titleFontSizeRes;
    private final int titleFontTypeRes;

    public NoticeBarDisplayModel2(String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, boolean z, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(charSequence, "title");
        this.id = str;
        this.containerContentDescriptionValue = str2;
        this.titleContentDescriptionValue = str3;
        this.showMoreContentDescriptionValue = str4;
        this.showLessContentDescriptionValue = str5;
        this.descriptionContentDescriptionValue = str6;
        this.icon = drawable;
        this.iconBackgroundColorRes = num;
        this.iconContentDescriptionValue = str7;
        this.title = charSequence;
        this.isDescriptionVisible = z;
        this.description = charSequence2;
        this.showMoreText = charSequence3;
        this.showLessText = charSequence4;
        this.backgroundColorRes = num2;
        this.titleFontSizeRes = i;
        this.titleFontColorRes = i2;
        this.titleFontTypeRes = i3;
        this.descriptionFontSizeRes = i4;
        this.descriptionFontColorRes = i5;
        this.descriptionFontTypeRes = i6;
        this.showTextFontColorRes = i7;
        this.showTextFontSizeRes = i8;
        this.showTextFontTypeRes = i9;
    }

    public static /* synthetic */ NoticeBarDisplayModel2 copy$default(NoticeBarDisplayModel2 noticeBarDisplayModel2, String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, boolean z, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
        int i11;
        int i12;
        String str8 = (i10 & 1) != 0 ? noticeBarDisplayModel2.id : str;
        String str9 = (i10 & 2) != 0 ? noticeBarDisplayModel2.containerContentDescriptionValue : str2;
        String str10 = (i10 & 4) != 0 ? noticeBarDisplayModel2.titleContentDescriptionValue : str3;
        String str11 = (i10 & 8) != 0 ? noticeBarDisplayModel2.showMoreContentDescriptionValue : str4;
        String str12 = (i10 & 16) != 0 ? noticeBarDisplayModel2.showLessContentDescriptionValue : str5;
        String str13 = (i10 & 32) != 0 ? noticeBarDisplayModel2.descriptionContentDescriptionValue : str6;
        Drawable drawable2 = (i10 & 64) != 0 ? noticeBarDisplayModel2.icon : drawable;
        Integer num3 = (i10 & 128) != 0 ? noticeBarDisplayModel2.iconBackgroundColorRes : num;
        String str14 = (i10 & 256) != 0 ? noticeBarDisplayModel2.iconContentDescriptionValue : str7;
        CharSequence charSequence5 = (i10 & 512) != 0 ? noticeBarDisplayModel2.title : charSequence;
        boolean z2 = (i10 & 1024) != 0 ? noticeBarDisplayModel2.isDescriptionVisible : z;
        CharSequence charSequence6 = (i10 & 2048) != 0 ? noticeBarDisplayModel2.description : charSequence2;
        CharSequence charSequence7 = (i10 & C4Constants.DocumentFlags.EXISTS) != 0 ? noticeBarDisplayModel2.showMoreText : charSequence3;
        CharSequence charSequence8 = (i10 & 8192) != 0 ? noticeBarDisplayModel2.showLessText : charSequence4;
        String str15 = str8;
        Integer num4 = (i10 & 16384) != 0 ? noticeBarDisplayModel2.backgroundColorRes : num2;
        int i13 = (i10 & 32768) != 0 ? noticeBarDisplayModel2.titleFontSizeRes : i;
        int i14 = (i10 & 65536) != 0 ? noticeBarDisplayModel2.titleFontColorRes : i2;
        int i15 = (i10 & 131072) != 0 ? noticeBarDisplayModel2.titleFontTypeRes : i3;
        int i16 = (i10 & 262144) != 0 ? noticeBarDisplayModel2.descriptionFontSizeRes : i4;
        int i17 = (i10 & 524288) != 0 ? noticeBarDisplayModel2.descriptionFontColorRes : i5;
        int i18 = (i10 & 1048576) != 0 ? noticeBarDisplayModel2.descriptionFontTypeRes : i6;
        int i19 = (i10 & 2097152) != 0 ? noticeBarDisplayModel2.showTextFontColorRes : i7;
        int i20 = (i10 & 4194304) != 0 ? noticeBarDisplayModel2.showTextFontSizeRes : i8;
        if ((i10 & 8388608) != 0) {
            i12 = i20;
            i11 = noticeBarDisplayModel2.showTextFontTypeRes;
        } else {
            i11 = i9;
            i12 = i20;
        }
        return noticeBarDisplayModel2.copy(str15, str9, str10, str11, str12, str13, drawable2, num3, str14, charSequence5, z2, charSequence6, charSequence7, charSequence8, num4, i13, i14, i15, i16, i17, i18, i19, i12, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsDescriptionVisible() {
        return this.isDescriptionVisible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CharSequence getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CharSequence getShowMoreText() {
        return this.showMoreText;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CharSequence getShowLessText() {
        return this.showLessText;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTitleFontSizeRes() {
        return this.titleFontSizeRes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getTitleFontColorRes() {
        return this.titleFontColorRes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getTitleFontTypeRes() {
        return this.titleFontTypeRes;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getDescriptionFontSizeRes() {
        return this.descriptionFontSizeRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getDescriptionFontColorRes() {
        return this.descriptionFontColorRes;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getDescriptionFontTypeRes() {
        return this.descriptionFontTypeRes;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getShowTextFontColorRes() {
        return this.showTextFontColorRes;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getShowTextFontSizeRes() {
        return this.showTextFontSizeRes;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getShowTextFontTypeRes() {
        return this.showTextFontTypeRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowMoreContentDescriptionValue() {
        return this.showMoreContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowLessContentDescriptionValue() {
        return this.showLessContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescriptionContentDescriptionValue() {
        return this.descriptionContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    public final NoticeBarDisplayModel2 copy(String id, String containerContentDescriptionValue, String titleContentDescriptionValue, String showMoreContentDescriptionValue, String showLessContentDescriptionValue, String descriptionContentDescriptionValue, Drawable icon, Integer iconBackgroundColorRes, String iconContentDescriptionValue, CharSequence title, boolean isDescriptionVisible, CharSequence description, CharSequence showMoreText, CharSequence showLessText, Integer backgroundColorRes, int titleFontSizeRes, int titleFontColorRes, int titleFontTypeRes, int descriptionFontSizeRes, int descriptionFontColorRes, int descriptionFontTypeRes, int showTextFontColorRes, int showTextFontSizeRes, int showTextFontTypeRes) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(title, "title");
        return new NoticeBarDisplayModel2(id, containerContentDescriptionValue, titleContentDescriptionValue, showMoreContentDescriptionValue, showLessContentDescriptionValue, descriptionContentDescriptionValue, icon, iconBackgroundColorRes, iconContentDescriptionValue, title, isDescriptionVisible, description, showMoreText, showLessText, backgroundColorRes, titleFontSizeRes, titleFontColorRes, titleFontTypeRes, descriptionFontSizeRes, descriptionFontColorRes, descriptionFontTypeRes, showTextFontColorRes, showTextFontSizeRes, showTextFontTypeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeBarDisplayModel2)) {
            return false;
        }
        NoticeBarDisplayModel2 noticeBarDisplayModel2 = (NoticeBarDisplayModel2) other;
        return Intrinsics.areEqual(this.id, noticeBarDisplayModel2.id) && Intrinsics.areEqual(this.containerContentDescriptionValue, noticeBarDisplayModel2.containerContentDescriptionValue) && Intrinsics.areEqual(this.titleContentDescriptionValue, noticeBarDisplayModel2.titleContentDescriptionValue) && Intrinsics.areEqual(this.showMoreContentDescriptionValue, noticeBarDisplayModel2.showMoreContentDescriptionValue) && Intrinsics.areEqual(this.showLessContentDescriptionValue, noticeBarDisplayModel2.showLessContentDescriptionValue) && Intrinsics.areEqual(this.descriptionContentDescriptionValue, noticeBarDisplayModel2.descriptionContentDescriptionValue) && Intrinsics.areEqual(this.icon, noticeBarDisplayModel2.icon) && Intrinsics.areEqual(this.iconBackgroundColorRes, noticeBarDisplayModel2.iconBackgroundColorRes) && Intrinsics.areEqual(this.iconContentDescriptionValue, noticeBarDisplayModel2.iconContentDescriptionValue) && Intrinsics.areEqual(this.title, noticeBarDisplayModel2.title) && this.isDescriptionVisible == noticeBarDisplayModel2.isDescriptionVisible && Intrinsics.areEqual(this.description, noticeBarDisplayModel2.description) && Intrinsics.areEqual(this.showMoreText, noticeBarDisplayModel2.showMoreText) && Intrinsics.areEqual(this.showLessText, noticeBarDisplayModel2.showLessText) && Intrinsics.areEqual(this.backgroundColorRes, noticeBarDisplayModel2.backgroundColorRes) && this.titleFontSizeRes == noticeBarDisplayModel2.titleFontSizeRes && this.titleFontColorRes == noticeBarDisplayModel2.titleFontColorRes && this.titleFontTypeRes == noticeBarDisplayModel2.titleFontTypeRes && this.descriptionFontSizeRes == noticeBarDisplayModel2.descriptionFontSizeRes && this.descriptionFontColorRes == noticeBarDisplayModel2.descriptionFontColorRes && this.descriptionFontTypeRes == noticeBarDisplayModel2.descriptionFontTypeRes && this.showTextFontColorRes == noticeBarDisplayModel2.showTextFontColorRes && this.showTextFontSizeRes == noticeBarDisplayModel2.showTextFontSizeRes && this.showTextFontTypeRes == noticeBarDisplayModel2.showTextFontTypeRes;
    }

    public final Integer getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final String getDescriptionContentDescriptionValue() {
        return this.descriptionContentDescriptionValue;
    }

    public final int getDescriptionFontColorRes() {
        return this.descriptionFontColorRes;
    }

    public final int getDescriptionFontSizeRes() {
        return this.descriptionFontSizeRes;
    }

    public final int getDescriptionFontTypeRes() {
        return this.descriptionFontTypeRes;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    public final String getId() {
        return this.id;
    }

    public final String getShowLessContentDescriptionValue() {
        return this.showLessContentDescriptionValue;
    }

    public final CharSequence getShowLessText() {
        return this.showLessText;
    }

    public final String getShowMoreContentDescriptionValue() {
        return this.showMoreContentDescriptionValue;
    }

    public final CharSequence getShowMoreText() {
        return this.showMoreText;
    }

    public final int getShowTextFontColorRes() {
        return this.showTextFontColorRes;
    }

    public final int getShowTextFontSizeRes() {
        return this.showTextFontSizeRes;
    }

    public final int getShowTextFontTypeRes() {
        return this.showTextFontTypeRes;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    public final int getTitleFontColorRes() {
        return this.titleFontColorRes;
    }

    public final int getTitleFontSizeRes() {
        return this.titleFontSizeRes;
    }

    public final int getTitleFontTypeRes() {
        return this.titleFontTypeRes;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.containerContentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleContentDescriptionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showMoreContentDescriptionValue;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showLessContentDescriptionValue;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.descriptionContentDescriptionValue;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode7 = (iHashCode6 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.iconBackgroundColorRes;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.iconContentDescriptionValue;
        int iHashCode9 = (((((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.isDescriptionVisible)) * 31;
        CharSequence charSequence = this.description;
        int iHashCode10 = (iHashCode9 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.showMoreText;
        int iHashCode11 = (iHashCode10 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.showLessText;
        int iHashCode12 = (iHashCode11 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        Integer num2 = this.backgroundColorRes;
        return ((((((((((((((((((iHashCode12 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.titleFontSizeRes)) * 31) + Integer.hashCode(this.titleFontColorRes)) * 31) + Integer.hashCode(this.titleFontTypeRes)) * 31) + Integer.hashCode(this.descriptionFontSizeRes)) * 31) + Integer.hashCode(this.descriptionFontColorRes)) * 31) + Integer.hashCode(this.descriptionFontTypeRes)) * 31) + Integer.hashCode(this.showTextFontColorRes)) * 31) + Integer.hashCode(this.showTextFontSizeRes)) * 31) + Integer.hashCode(this.showTextFontTypeRes);
    }

    public final boolean isDescriptionVisible() {
        return this.isDescriptionVisible;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.containerContentDescriptionValue;
        String str3 = this.titleContentDescriptionValue;
        String str4 = this.showMoreContentDescriptionValue;
        String str5 = this.showLessContentDescriptionValue;
        String str6 = this.descriptionContentDescriptionValue;
        Drawable drawable = this.icon;
        Integer num = this.iconBackgroundColorRes;
        String str7 = this.iconContentDescriptionValue;
        CharSequence charSequence = this.title;
        boolean z = this.isDescriptionVisible;
        CharSequence charSequence2 = this.description;
        CharSequence charSequence3 = this.showMoreText;
        CharSequence charSequence4 = this.showLessText;
        return "NoticeBarDisplayModel2(id=" + str + ", containerContentDescriptionValue=" + str2 + ", titleContentDescriptionValue=" + str3 + ", showMoreContentDescriptionValue=" + str4 + ", showLessContentDescriptionValue=" + str5 + ", descriptionContentDescriptionValue=" + str6 + ", icon=" + drawable + ", iconBackgroundColorRes=" + num + ", iconContentDescriptionValue=" + str7 + ", title=" + ((Object) charSequence) + ", isDescriptionVisible=" + z + ", description=" + ((Object) charSequence2) + ", showMoreText=" + ((Object) charSequence3) + ", showLessText=" + ((Object) charSequence4) + ", backgroundColorRes=" + this.backgroundColorRes + ", titleFontSizeRes=" + this.titleFontSizeRes + ", titleFontColorRes=" + this.titleFontColorRes + ", titleFontTypeRes=" + this.titleFontTypeRes + ", descriptionFontSizeRes=" + this.descriptionFontSizeRes + ", descriptionFontColorRes=" + this.descriptionFontColorRes + ", descriptionFontTypeRes=" + this.descriptionFontTypeRes + ", showTextFontColorRes=" + this.showTextFontColorRes + ", showTextFontSizeRes=" + this.showTextFontSizeRes + ", showTextFontTypeRes=" + this.showTextFontTypeRes + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NoticeBarDisplayModel2(String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, boolean z, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        if ((i10 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str8 = string;
        } else {
            str8 = str;
        }
        this(str8, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : drawable, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : str7, charSequence, (i10 & 1024) != 0 ? false : z, (i10 & 2048) != 0 ? null : charSequence2, (i10 & C4Constants.DocumentFlags.EXISTS) != 0 ? null : charSequence3, (i10 & 8192) != 0 ? null : charSequence4, (i10 & 16384) != 0 ? null : num2, (32768 & i10) != 0 ? j70.d.font_size_16 : i, (65536 & i10) != 0 ? j70.c.hyperion_slate_900 : i2, (131072 & i10) != 0 ? f.twdc_font_heavy : i3, (262144 & i10) != 0 ? j70.d.font_size_16 : i4, (524288 & i10) != 0 ? j70.c.hyperion_slate_900 : i5, (1048576 & i10) != 0 ? f.twdc_font_medium : i6, (2097152 & i10) != 0 ? j70.c.hyperion_blue_700 : i7, (4194304 & i10) != 0 ? j70.d.font_size_16 : i8, (i10 & 8388608) != 0 ? f.twdc_font_heavy : i9);
    }
}
