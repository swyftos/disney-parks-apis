package com.disney.wdpro.message_center.service.model;

import android.content.Context;
import com.disney.wdpro.message_center.R;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.SHDRTime;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseMessageModel {
    private static final String DEST_TIME_SPLIT = "-";
    private static final int ONE_MINUTE_IN_MILLISECONDS = 60000;
    private static final String SOURCE_TIME_SPLIT = "-";
    private String content;
    private SHDRTime disneyTimeUtil;
    private MessageExtras extras;
    private String id;
    private boolean isRead;
    private Date receivedDate;
    private String time;
    private String title;

    public class MessageExtras implements Serializable {

        @SerializedName("deeplink-url")
        private String deepLinkUrl;

        @SerializedName("hybrid-url")
        private String hybridUrl;
        private String imageUrl;

        @SerializedName("message.type")
        private String messageType;

        @SerializedName("onesourceid")
        private String oneSourceId;

        @SerializedName("web-url")
        private String webUrl;

        public MessageExtras() {
        }

        public String getDeepLinkUrl() {
            return this.deepLinkUrl;
        }

        public String getHybridUrl() {
            return this.hybridUrl;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getMessageType() {
            return this.messageType;
        }

        public String getOneSourceId() {
            return this.oneSourceId;
        }

        public String getWebUrl() {
            return this.webUrl;
        }
    }

    private long getTimeMilliseconds() {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(this.time);
            this.receivedDate = date;
            return date.getTime();
        } catch (ParseException e) {
            ExceptionHandler.parse(e);
            return 0L;
        }
    }

    public String getContent() {
        return this.content;
    }

    public MessageExtras getExtras() {
        return this.extras;
    }

    public String getIntuitiveReceiveTime(Context context) {
        int length;
        String str = this.time;
        String[] strArrSplit = str.split(" ");
        long timeMilliseconds = getTimeMilliseconds();
        if (this.disneyTimeUtil == null) {
            this.disneyTimeUtil = new SHDRTime(context);
        }
        if (timeMilliseconds > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - timeMilliseconds;
            Date time = Calendar.getInstance().getTime();
            int iDaysBetween = this.disneyTimeUtil.daysBetween(this.receivedDate, time);
            if (jCurrentTimeMillis <= 60000) {
                return context.getString(R.string.message_just_received);
            }
            if (iDaysBetween == 0) {
                if (strArrSplit.length > 1 && (length = strArrSplit[1].length()) > 5) {
                    return strArrSplit[1].substring(0, length - 3);
                }
            } else {
                if (iDaysBetween == 1) {
                    return context.getString(R.string.message_yesterday_received);
                }
                if (this.disneyTimeUtil.isSameYear(this.receivedDate, time)) {
                    if (strArrSplit.length > 0) {
                        String[] strArrSplit2 = strArrSplit[0].split(Constants.STRIP_LINE);
                        if (strArrSplit2.length > 2) {
                            return strArrSplit2[1] + Constants.STRIP_LINE + strArrSplit2[2];
                        }
                    }
                } else if (strArrSplit.length > 0) {
                    return strArrSplit[0].replace(Constants.STRIP_LINE, Constants.STRIP_LINE);
                }
            }
        }
        return str;
    }

    public String getMessageId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public void setRead(boolean z) {
        this.isRead = z;
    }
}
