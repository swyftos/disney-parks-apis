package com.disney.wdpro.virtualqueue.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.collect.n1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "Landroid/os/Parcelable;", "id", "", "name", "tabContentId", VirtualQueueConstants.CONTENT_ID, "externalDefinitionId", "categoryContentId", "description", "disclaimer", "queues", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getTabContentId", "getContentId", "getExternalDefinitionId", "getCategoryContentId", "getDescription", "getDisclaimer", "getQueues", "()Ljava/util/List;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Hub implements Parcelable {

    @Nullable
    private final String categoryContentId;

    @Nullable
    private final String contentId;

    @Nullable
    private final String description;

    @Nullable
    private final String disclaimer;

    @NotNull
    private final String externalDefinitionId;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    private final List<String> queues;

    @NotNull
    private final String tabContentId;

    @NotNull
    public static final Parcelable.Creator<Hub> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Hub> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Hub createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Hub(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Hub[] newArray(int i) {
            return new Hub[i];
        }
    }

    public Hub() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    public final String getCategoryContentId() {
        return this.categoryContentId;
    }

    @Nullable
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final String getExternalDefinitionId() {
        return this.externalDefinitionId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<String> getQueues() {
        return this.queues;
    }

    @NotNull
    public final String getTabContentId() {
        return this.tabContentId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.tabContentId);
        dest.writeString(this.contentId);
        dest.writeString(this.externalDefinitionId);
        dest.writeString(this.categoryContentId);
        dest.writeString(this.description);
        dest.writeString(this.disclaimer);
        dest.writeStringList(this.queues);
    }

    public Hub(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "tabContentId");
        Intrinsics.checkNotNullParameter(str5, "externalDefinitionId");
        Intrinsics.checkNotNullParameter(list, "queues");
        this.id = str;
        this.name = str2;
        this.tabContentId = str3;
        this.contentId = str4;
        this.externalDefinitionId = str5;
        this.categoryContentId = str6;
        this.description = str7;
        this.disclaimer = str8;
        this.queues = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Hub(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        str3 = (i & 4) != 0 ? "" : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? "" : str5;
        str6 = (i & 32) != 0 ? null : str6;
        str7 = (i & 64) != 0 ? null : str7;
        str8 = (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? null : str8;
        if ((i & 256) != 0) {
            list = n1.m();
            Intrinsics.checkNotNullExpressionValue(list, "newLinkedList(...)");
        }
        this(str, str2, str3, str4, str5, str6, str7, str8, list);
    }
}
