package co.ujet.android.clean.entity.menu;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.VoiceCallChannel;
import co.ujet.android.clean.entity.menu.setting.AfterHoursMenuSetting;
import co.ujet.android.clean.entity.menu.setting.SdkMenuSetting;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.couchbase.lite.internal.core.C4Replicator;
import com.twilio.voice.EventGroupType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Menu implements Parcelable {
    public static final Parcelable.Creator<Menu> CREATOR = new Parcelable.Creator<Menu>() { // from class: co.ujet.android.clean.entity.menu.Menu.1
        @Override // android.os.Parcelable.Creator
        public final Menu createFromParcel(Parcel parcel) {
            return new Menu(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Menu[] newArray(int i) {
            return new Menu[i];
        }
    };
    private transient AfterHoursMenuSetting afterHoursMenuSetting;

    @SerializedName(C4Replicator.REPLICATOR_OPTION_CHANNELS)
    private Channels channels;

    @SerializedName("children")
    private Menu[] children;

    @SerializedName("deflection_from")
    private DeflectionToQueueSetting[] deflectionToQueueSettings;

    @SerializedName("hidden")
    private boolean hidden;

    @SerializedName("id")
    private int id;

    @SerializedName("key")
    private String key;

    @SerializedName("name")
    private String name;

    @SerializedName("parent_id")
    private int parentId;

    @SerializedName("position")
    private int position;

    @SerializedName("redirection_extra")
    private MenuContactOption redirect;
    private transient SdkMenuSetting sdkMenuSetting;

    @SerializedName(EventGroupType.SETTINGS_GROUP)
    private MenuSetting[] settings;

    @Keep
    public Menu() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AfterHoursMenuSetting getAfterHoursMenuSetting() {
        if (this.afterHoursMenuSetting == null) {
            for (MenuSetting menuSetting : this.settings) {
                if (menuSetting.a() != null) {
                    this.afterHoursMenuSetting = menuSetting.a();
                }
            }
            if (this.afterHoursMenuSetting == null) {
                this.afterHoursMenuSetting = new AfterHoursMenuSetting();
            }
        }
        return this.afterHoursMenuSetting;
    }

    public Channels getChannels() {
        if (this.channels == null) {
            this.channels = new Channels();
        }
        return this.channels;
    }

    public Menu[] getChildren() {
        Menu[] menuArr = this.children;
        return menuArr == null ? new Menu[0] : menuArr;
    }

    public List<Channel> getEnabledChannels() {
        return getChannels().a(null);
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public DeflectionToQueueSetting[] getQueueDeflection() {
        DeflectionToQueueSetting[] deflectionToQueueSettingArr = this.deflectionToQueueSettings;
        if (deflectionToQueueSettingArr == null) {
            return null;
        }
        return deflectionToQueueSettingArr;
    }

    public String getRecordingOption() {
        VoiceCallChannel voiceCallChannelC;
        Channels channels = this.channels;
        if (channels == null || (voiceCallChannelC = channels.getVoiceCallChannel()) == null) {
            return null;
        }
        return voiceCallChannelC.getRecordingOption();
    }

    public MenuContactOption getRedirect() {
        return this.redirect;
    }

    public SdkMenuSetting getSdkMenuSetting() {
        if (this.sdkMenuSetting == null) {
            for (MenuSetting menuSetting : this.settings) {
                if (menuSetting.b() != null) {
                    this.sdkMenuSetting = menuSetting.b();
                    break;
                }
            }
            if (this.sdkMenuSetting == null) {
                this.sdkMenuSetting = new SdkMenuSetting();
            }
        }
        return this.sdkMenuSetting;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isLeafMenu() {
        Menu[] menuArr = this.children;
        return menuArr == null || menuArr.length == 0;
    }

    public void setChildren(Menu[] menuArr) {
        this.children = menuArr;
        for (Menu menu : menuArr) {
            if (menu.getQueueDeflection() != null) {
                menu.setQueueDeflection(menu.getQueueDeflection());
            }
        }
    }

    public void setQueueDeflection(DeflectionToQueueSetting[] deflectionToQueueSettingArr) {
        this.deflectionToQueueSettings = deflectionToQueueSettingArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.parentId);
        parcel.writeString(this.name);
        parcel.writeString(this.key);
        parcel.writeInt(this.position);
        parcel.writeTypedArray(this.children, i);
        parcel.writeByte(this.hidden ? (byte) 1 : (byte) 0);
    }

    public Menu(Parcel parcel) {
        this.id = parcel.readInt();
        this.parentId = parcel.readInt();
        this.name = parcel.readString();
        this.key = parcel.readString();
        this.position = parcel.readInt();
        this.children = (Menu[]) parcel.createTypedArray(CREATOR);
        this.hidden = parcel.readByte() != 0;
    }
}
