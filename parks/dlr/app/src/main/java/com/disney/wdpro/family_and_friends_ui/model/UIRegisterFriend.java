package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.SharePhotoPassClassificationType;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006'"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "builder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend$Builder;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "accessClassification", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "getAccessClassification", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "setAccessClassification", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "getGroupClassification", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "setGroupClassification", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "shareClassification", "", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "getShareClassification", "()Ljava/util/List;", "setShareClassification", "(Ljava/util/List;)V", "writeToParcel", "", "dest", "flags", "", "Builder", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIRegisterFriend extends UIFriend {

    @Nullable
    private AccessClassificationType accessClassification;

    @Nullable
    private GroupClassificationType groupClassification;

    @Nullable
    private List<? extends SharePhotoPassClassificationType> shareClassification;

    @Nullable
    private final String swid;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIRegisterFriend> CREATOR = new Parcelable.Creator<UIRegisterFriend>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIRegisterFriend createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIRegisterFriend(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIRegisterFriend[] newArray(int size) {
            return new UIRegisterFriend[size];
        }
    };

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\rJ\u0010\u0010!\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0013J\u0016\u0010\"\u001a\u00020\u00002\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019J\u0010\u0010#\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0010\u0010$\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0014\u0010%\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019J\u0006\u0010'\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006)"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend$Builder;", "", "friendBuilder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "swid", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;Ljava/lang/String;)V", "getFriendBuilder", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "getSwid", "()Ljava/lang/String;", "accessClassification", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "getAccessClassification$family_and_friends_ui_release", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "setAccessClassification$family_and_friends_ui_release", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "getGroupClassification$family_and_friends_ui_release", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "setGroupClassification$family_and_friends_ui_release", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "shareClassification", "", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "getShareClassification$family_and_friends_ui_release", "()Ljava/util/List;", "setShareClassification$family_and_friends_ui_release", "(Ljava/util/List;)V", "withAccessClassification", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "withGroupClassification", "withSharePhotoPassClassificationType", "withAccessClassificationCode", "withGroupClassificationCode", "withSharePhotoPassClassificationCodes", "values", "build", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUIRegisterFriend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIRegisterFriend.kt\ncom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1#2:84\n1563#3:85\n1634#3,3:86\n*S KotlinDebug\n*F\n+ 1 UIRegisterFriend.kt\ncom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend$Builder\n*L\n70#1:85\n70#1:86,3\n*E\n"})
    public static final class Builder {

        @Nullable
        private AccessClassificationType accessClassification;

        @NotNull
        private final UIFriend.Builder friendBuilder;

        @Nullable
        private GroupClassificationType groupClassification;

        @Nullable
        private List<? extends SharePhotoPassClassificationType> shareClassification;

        @NotNull
        private final String swid;

        public Builder(@NotNull UIFriend.Builder builder, @NotNull String str) {
            Intrinsics.checkNotNullParameter(builder, "friendBuilder");
            Intrinsics.checkNotNullParameter(str, "swid");
            this.friendBuilder = builder;
            this.swid = str;
        }

        @NotNull
        public final UIRegisterFriend build() {
            return new UIRegisterFriend(this);
        }

        @Nullable
        /* JADX INFO: renamed from: getAccessClassification$family_and_friends_ui_release, reason: from getter */
        public final AccessClassificationType getAccessClassification() {
            return this.accessClassification;
        }

        @NotNull
        public final UIFriend.Builder getFriendBuilder() {
            return this.friendBuilder;
        }

        @Nullable
        /* JADX INFO: renamed from: getGroupClassification$family_and_friends_ui_release, reason: from getter */
        public final GroupClassificationType getGroupClassification() {
            return this.groupClassification;
        }

        @Nullable
        public final List<SharePhotoPassClassificationType> getShareClassification$family_and_friends_ui_release() {
            return this.shareClassification;
        }

        @NotNull
        public final String getSwid() {
            return this.swid;
        }

        public final void setAccessClassification$family_and_friends_ui_release(@Nullable AccessClassificationType accessClassificationType) {
            this.accessClassification = accessClassificationType;
        }

        public final void setGroupClassification$family_and_friends_ui_release(@Nullable GroupClassificationType groupClassificationType) {
            this.groupClassification = groupClassificationType;
        }

        public final void setShareClassification$family_and_friends_ui_release(@Nullable List<? extends SharePhotoPassClassificationType> list) {
            this.shareClassification = list;
        }

        @NotNull
        public final Builder withAccessClassification(@Nullable AccessClassificationType value) {
            this.accessClassification = value;
            return this;
        }

        @NotNull
        public final Builder withAccessClassificationCode(@Nullable String value) {
            return withAccessClassification(value != null ? AccessClassificationType.Companion.getAccessClassificationType(value) : null);
        }

        @NotNull
        public final Builder withGroupClassification(@Nullable GroupClassificationType value) {
            this.groupClassification = value;
            return this;
        }

        @NotNull
        public final Builder withGroupClassificationCode(@Nullable String value) {
            return withGroupClassification(value != null ? GroupClassificationType.Companion.getGroupClassificationType(value) : null);
        }

        @NotNull
        public final Builder withSharePhotoPassClassificationCodes(@NotNull List<String> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            List<String> list = values;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SharePhotoPassClassificationType.Companion.getSharePhotoPassClassificationType((String) it.next()));
            }
            return withSharePhotoPassClassificationType(arrayList);
        }

        @NotNull
        public final Builder withSharePhotoPassClassificationType(@Nullable List<? extends SharePhotoPassClassificationType> value) {
            this.shareClassification = value;
            return this;
        }
    }

    public /* synthetic */ UIRegisterFriend(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final List<SharePhotoPassClassificationType> getShareClassification() {
        return this.shareClassification;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    public final void setAccessClassification(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public final void setGroupClassification(@Nullable GroupClassificationType groupClassificationType) {
        this.groupClassification = groupClassificationType;
    }

    public final void setShareClassification(@Nullable List<? extends SharePhotoPassClassificationType> list) {
        this.shareClassification = list;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIFriend, com.disney.wdpro.family_and_friends_ui.model.UIPerson, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeString(this.swid);
        dest.writeSerializable(this.accessClassification);
        dest.writeSerializable(this.groupClassification);
        dest.writeList(this.shareClassification);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIRegisterFriend(@NotNull Builder builder) {
        super(builder.getFriendBuilder(), 0, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.swid = builder.getSwid();
        this.accessClassification = builder.getAccessClassification();
        this.groupClassification = builder.getGroupClassification();
        ArrayList arrayList = new ArrayList();
        List<SharePhotoPassClassificationType> shareClassification$family_and_friends_ui_release = builder.getShareClassification$family_and_friends_ui_release();
        if (shareClassification$family_and_friends_ui_release != null) {
            arrayList.addAll(shareClassification$family_and_friends_ui_release);
        }
        this.shareClassification = arrayList;
    }

    private UIRegisterFriend(Parcel parcel) {
        super(parcel, 0, 2, (DefaultConstructorMarker) null);
        this.swid = parcel.readString();
        this.accessClassification = parcel.readSerializable();
        this.groupClassification = parcel.readSerializable();
        ArrayList arrayListI = n1.i();
        parcel.readList(arrayListI, SharePhotoPassClassificationType.class.getClassLoader());
        this.shareClassification = arrayListI;
    }
}
