package co.ujet.android.ui.picker;

import android.os.Parcel;
import android.os.Parcelable;
import co.ujet.android.ui.R;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PickerSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0002&'B\u000f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010!\u001a\u00020\tH\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\tH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR\u001a\u0010\u001e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\r¨\u0006("}, d2 = {"Lco/ujet/android/ui/picker/PickerSettings;", "Landroid/os/Parcelable;", "builder", "Lco/ujet/android/ui/picker/PickerSettings$Builder;", "(Lco/ujet/android/ui/picker/PickerSettings$Builder;)V", "input", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "getBackgroundColor", "()I", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(I)V", "colorTextCenter", "getColorTextCenter", "setColorTextCenter", "colorTextNoCenter", "getColorTextNoCenter", "setColorTextNoCenter", OnBoardMetricsAnalyticsConstants.ITEMS, "", "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "position", "getPosition", "setPosition", "separatorColor", "getSeparatorColor", "setSeparatorColor", "describeContents", "writeToParcel", "", "dest", "flags", "Builder", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPickerSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerSettings.kt\nco/ujet/android/ui/picker/PickerSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class PickerSettings implements Parcelable {
    private int backgroundColor;
    private int colorTextCenter;
    private int colorTextNoCenter;
    private List<String> items;
    private int position;
    private int separatorColor;

    @JvmField
    public static final Parcelable.Creator<PickerSettings> CREATOR = new Parcelable.Creator<PickerSettings>() { // from class: co.ujet.android.ui.picker.PickerSettings$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickerSettings createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new PickerSettings(source, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickerSettings[] newArray(int size) {
            return new PickerSettings[size];
        }
    };

    public /* synthetic */ PickerSettings(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public /* synthetic */ PickerSettings(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<String> getItems() {
        return this.items;
    }

    public final void setItems(List<String> list) {
        this.items = list;
    }

    public final int getColorTextCenter() {
        return this.colorTextCenter;
    }

    public final void setColorTextCenter(int i) {
        this.colorTextCenter = i;
    }

    public final int getColorTextNoCenter() {
        return this.colorTextNoCenter;
    }

    public final void setColorTextNoCenter(int i) {
        this.colorTextNoCenter = i;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final int getSeparatorColor() {
        return this.separatorColor;
    }

    public final void setSeparatorColor(int i) {
        this.separatorColor = i;
    }

    private PickerSettings(Builder builder) {
        this.items = builder.getMItems();
        this.colorTextCenter = builder.getColorTextCenter();
        this.colorTextNoCenter = builder.getColorTextNoCenter();
        this.backgroundColor = builder.getBackgroundColor();
        this.position = builder.getPosition();
        this.separatorColor = builder.getSeparatorColor();
    }

    private PickerSettings(Parcel parcel) {
        List<String> list = this.items;
        if (list != null) {
            parcel.readStringList(list);
        } else {
            ArrayList arrayList = new ArrayList();
            this.items = arrayList;
            parcel.readStringList(arrayList);
        }
        this.colorTextCenter = parcel.readInt();
        this.colorTextNoCenter = parcel.readInt();
        this.backgroundColor = parcel.readInt();
        this.position = parcel.readInt();
        this.separatorColor = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.items);
        dest.writeInt(this.colorTextCenter);
        dest.writeInt(this.colorTextNoCenter);
        dest.writeInt(this.backgroundColor);
        dest.writeInt(this.position);
        dest.writeInt(this.separatorColor);
    }

    /* JADX INFO: compiled from: PickerSettings.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J#\u0010\u001f\u001a\u00020\u00002\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110 2\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0002\u0010!J\u001c\u0010\u001f\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0016\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\b¨\u0006\""}, d2 = {"Lco/ujet/android/ui/picker/PickerSettings$Builder;", "", "()V", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "getBackgroundColor", "()I", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(I)V", "colorTextCenter", "getColorTextCenter", "setColorTextCenter", "colorTextNoCenter", "getColorTextNoCenter", "setColorTextNoCenter", "mItems", "", "", "getMItems", "()Ljava/util/List;", "setMItems", "(Ljava/util/List;)V", "position", "getPosition", "setPosition", "separatorColor", "getSeparatorColor", "setSeparatorColor", "build", "Lco/ujet/android/ui/picker/PickerSettings;", "withBackgroundColor", "withItems", "", "([Ljava/lang/String;I)Lco/ujet/android/ui/picker/PickerSettings$Builder;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private List<String> mItems;
        private int position;
        private int separatorColor;
        private int colorTextCenter = R.color.ujet_primary;
        private int colorTextNoCenter = R.color.ujet_disabled;
        private int backgroundColor = R.color.ujet_background;

        public final List<String> getMItems() {
            return this.mItems;
        }

        public final void setMItems(List<String> list) {
            this.mItems = list;
        }

        public final int getColorTextCenter() {
            return this.colorTextCenter;
        }

        public final void setColorTextCenter(int i) {
            this.colorTextCenter = i;
        }

        public final int getColorTextNoCenter() {
            return this.colorTextNoCenter;
        }

        public final void setColorTextNoCenter(int i) {
            this.colorTextNoCenter = i;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final void setBackgroundColor(int i) {
            this.backgroundColor = i;
        }

        public final int getPosition() {
            return this.position;
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public final int getSeparatorColor() {
            return this.separatorColor;
        }

        public final void setSeparatorColor(int i) {
            this.separatorColor = i;
        }

        public final Builder withItems(List<String> mItems, int position) {
            Intrinsics.checkNotNullParameter(mItems, "mItems");
            this.mItems = mItems;
            this.position = position;
            return this;
        }

        public final Builder withItems(String[] mItems, int position) {
            Intrinsics.checkNotNullParameter(mItems, "mItems");
            this.mItems = ArraysKt.asList(mItems);
            this.position = position;
            return this;
        }

        public final Builder withBackgroundColor(int backgroundColor) {
            this.backgroundColor = backgroundColor;
            return this;
        }

        public final PickerSettings build() {
            return new PickerSettings(this, (DefaultConstructorMarker) null);
        }
    }
}
