package com.disney.wdpro.facility.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ExtraInsModel implements Serializable {

    @SerializedName("FacilityCloseAction")
    private FacilityCloseAction facilityCloseAction;

    @SerializedName("featuredDishesUrl")
    private FeaturedDishesUrl featuredDishesUrl;

    @SerializedName("reserveEntries")
    private ReserveEntries reserveEntries;

    public class ActivityTitle implements Serializable {

        @SerializedName("lang")
        private String lang;

        @SerializedName("selected")
        private boolean selected;

        @SerializedName("title")
        private String title;

        public ActivityTitle() {
        }

        public String getLang() {
            String str = this.lang;
            return str == null ? "" : str;
        }

        public String getTitle() {
            String str = this.title;
            return str == null ? "" : str;
        }

        public boolean isSelected() {
            return this.selected;
        }

        public void setLang(String str) {
            this.lang = str;
        }

        public void setSelected(boolean z) {
            this.selected = z;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public class FacilityCloseAction implements Serializable {

        @SerializedName("facilityRule")
        private String facilityRule;

        public FacilityCloseAction() {
        }

        public String getFacilityRule() {
            return this.facilityRule;
        }
    }

    public class FeaturedDishesUrl implements Serializable {

        @SerializedName("facilityRule")
        private String facilityRule;

        public FeaturedDishesUrl() {
        }

        public String getFacilityRule() {
            return this.facilityRule;
        }
    }

    public class ReserveEntries implements Serializable {

        @SerializedName("reserveEntries")
        private List<ReserveEntriesBean> reserveEntries;

        public ReserveEntries() {
        }

        public List<ReserveEntriesBean> getReserveEntries() {
            return this.reserveEntries;
        }
    }

    public class ReserveEntriesBean implements Serializable {

        @SerializedName("activeToggle")
        private boolean activeToggle;

        @SerializedName("i18nInfo")
        private List<ActivityTitle> activityTitles;

        @SerializedName("reserveIcon")
        private List<ReserveIcon> reserveIcon;

        @SerializedName("reserveURL")
        private ReserveURL reserveURL;

        public ReserveEntriesBean() {
        }

        public List<ActivityTitle> getActivityTitles() {
            return this.activityTitles;
        }

        public String getReserveIconUrl() {
            List<ReserveIcon> list = this.reserveIcon;
            return (list == null || list.size() <= 0) ? "" : this.reserveIcon.get(0).getUrl();
        }

        public List<ReserveIcon> getReserveIcons() {
            return this.reserveIcon;
        }

        public ReserveURL getReserveURL() {
            return this.reserveURL;
        }

        public String getRoutPath() {
            ReserveURL reserveURL = this.reserveURL;
            if (reserveURL == null) {
                return "";
            }
            boolean zIsEmpty = TextUtils.isEmpty(reserveURL.getLastPath());
            ReserveURL reserveURL2 = this.reserveURL;
            return !zIsEmpty ? reserveURL2.getLastPath() : reserveURL2.getPath();
        }

        public String getTitleEn() {
            for (ActivityTitle activityTitle : this.activityTitles) {
                if (activityTitle.getLang().toLowerCase().contains("en".toLowerCase())) {
                    return activityTitle.getTitle();
                }
            }
            return "";
        }

        public String getTitleZh() {
            for (ActivityTitle activityTitle : this.activityTitles) {
                if (activityTitle.getLang().toLowerCase().contains("zh".toLowerCase())) {
                    return activityTitle.getTitle();
                }
            }
            return "";
        }

        public boolean isActiveToggle() {
            return this.activeToggle;
        }
    }

    public class ReserveIcon implements Serializable {

        @SerializedName("url")
        private String url;

        public ReserveIcon() {
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public class ReserveURL implements Serializable {

        @SerializedName("lastPath")
        private String lastPath;

        @SerializedName("path")
        private String path;

        public ReserveURL() {
        }

        public String getLastPath() {
            return this.lastPath;
        }

        public String getPath() {
            return this.path;
        }

        public void setLastPath(String str) {
            this.lastPath = str;
        }

        public void setPath(String str) {
            this.path = str;
        }
    }

    public FacilityCloseAction getFacilityCloseAction() {
        return this.facilityCloseAction;
    }

    public FeaturedDishesUrl getFeaturedDishesUrl() {
        return this.featuredDishesUrl;
    }

    public List<ReserveEntriesBean> getReserveEntries() {
        ReserveEntries reserveEntries = this.reserveEntries;
        if (reserveEntries != null) {
            return reserveEntries.reserveEntries;
        }
        return null;
    }
}
