package com.disney.wdpro.shdr.push_lib;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.shdr.push_lib.utils.PushUtil;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class TagAliasOperatorHelper {
    public static final int ACTION_ADD = 1;
    public static final int ACTION_CHECK = 6;
    public static final int ACTION_CLEAN = 4;
    public static final int ACTION_DELETE = 3;
    public static final int ACTION_GET = 5;
    public static final int ACTION_LOCALE_CHANGED = 111;
    public static final int ACTION_ON_PROPERTY_CHANGED = 110;
    public static final int ACTION_SET = 2;
    public static final int DELAY_SEND_ACTION = 1;
    private static final String TAG = "JIGUANG-TagAliasHelper";
    private static TagAliasOperatorHelper mInstance = null;
    public static int sequence = 1;
    public static Set<String> setTags = new LinkedHashSet();
    private Context context;
    private HashMap<Integer, TagAliasBean> tagAliasActionCache = new HashMap<>();
    private Handler delaySendHandler = new Handler() { // from class: com.disney.wdpro.shdr.push_lib.TagAliasOperatorHelper.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 1 && (obj = message.obj) != null && (obj instanceof TagAliasBean)) {
                TagAliasOperatorHelper.sequence++;
                TagAliasBean tagAliasBean = (TagAliasBean) obj;
                TagAliasOperatorHelper.this.tagAliasActionCache.put(Integer.valueOf(TagAliasOperatorHelper.sequence), tagAliasBean);
                if (TagAliasOperatorHelper.this.context != null) {
                    TagAliasOperatorHelper tagAliasOperatorHelper = TagAliasOperatorHelper.this;
                    tagAliasOperatorHelper.handleAction(tagAliasOperatorHelper.context, TagAliasOperatorHelper.sequence, tagAliasBean);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    public static class TagAliasBean {
        public int action;
        public String alias;
        public boolean isAliasAction;
        public Set<String> tags;

        public String toString() {
            return "TagAliasBean{action=" + this.action + ", tags=" + this.tags + ", alias='" + this.alias + "', isAliasAction=" + this.isAliasAction + '}';
        }
    }

    private TagAliasOperatorHelper() {
    }

    private boolean RetryActionIfNeeded(int i, TagAliasBean tagAliasBean) {
        if (!PushUtil.isConnected(this.context)) {
            return false;
        }
        if ((i != 6002 && i != 6014) || tagAliasBean == null) {
            return false;
        }
        Message message = new Message();
        message.what = 1;
        message.obj = tagAliasBean;
        this.delaySendHandler.sendMessageDelayed(message, 60000L);
        Toast.makeText(this.context, getRetryStr(tagAliasBean.isAliasAction, tagAliasBean.action, i), 0).show();
        return true;
    }

    private String getActionStr(int i) {
        switch (i) {
            case 1:
                return MyPlanTrackingConstants.ADD_CAT_NAME;
            case 2:
                return MyPlanTrackingConstants.SET_CTA_NAME;
            case 3:
                return "delete";
            case 4:
                return "clean";
            case 5:
                return "get";
            case 6:
                return MyPlanTrackingConstants.MYPLAN_CHECK_CTA_NAME;
            default:
                return "unkonw operation";
        }
    }

    public static TagAliasOperatorHelper getInstance() {
        if (mInstance == null) {
            synchronized (TagAliasOperatorHelper.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new TagAliasOperatorHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private static String getPhoneLanguage() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + Constants.STRIP_LINE + locale.getCountry();
    }

    private String getRetryStr(boolean z, int i, int i2) {
        return String.format(Locale.ENGLISH, "Failed to %s %s due to %s. Try again after 60s.", getActionStr(i), z ? "alias" : " tags", i2 == 6002 ? Constant.API_PARAMS_KEY_TIMEOUT : "server too busy");
    }

    public static void updateJPushTag(Context context, boolean z) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            linkedHashSet.add(JPushConstant.TAG_ON_PROPERTY);
        }
        if ("zh-CN".equalsIgnoreCase(getPhoneLanguage())) {
            linkedHashSet.add("zh");
            SharedPreferenceUtility.putString(context, JPushConstant.LOCALE, "zh-cn");
        } else {
            linkedHashSet.add("en");
            SharedPreferenceUtility.putString(context, JPushConstant.LOCALE, "en");
        }
        JPushInterface.setTags(context, ACTION_ON_PROPERTY_CHANGED, linkedHashSet);
    }

    public TagAliasBean get(int i) {
        return this.tagAliasActionCache.get(Integer.valueOf(i));
    }

    public void handleAction(Context context, int i, TagAliasBean tagAliasBean) {
        init(context);
        if (tagAliasBean == null) {
        }
        put(i, tagAliasBean);
        if (tagAliasBean.isAliasAction) {
            int i2 = tagAliasBean.action;
            if (i2 == 2) {
                JPushInterface.setAlias(context, i, tagAliasBean.alias);
                return;
            } else if (i2 == 3) {
                JPushInterface.deleteAlias(context, i);
                return;
            } else {
                if (i2 != 5) {
                    return;
                }
                JPushInterface.getAlias(context, i);
                return;
            }
        }
        switch (tagAliasBean.action) {
            case 1:
                JPushInterface.addTags(context, i, tagAliasBean.tags);
                break;
            case 2:
                JPushInterface.setTags(context, i, tagAliasBean.tags);
                break;
            case 3:
                JPushInterface.deleteTags(context, i, tagAliasBean.tags);
                break;
            case 4:
                JPushInterface.cleanTags(context, i);
                break;
            case 5:
                JPushInterface.getAllTags(context, i);
                break;
            case 6:
                JPushInterface.checkTagBindState(context, i, (String) tagAliasBean.tags.toArray()[0]);
                break;
        }
    }

    public void init(Context context) {
        if (context != null) {
            this.context = context.getApplicationContext();
        }
    }

    public void onAliasOperatorResult(Context context, JPushMessage jPushMessage) {
        int sequence2 = jPushMessage.getSequence();
        jPushMessage.getAlias();
        init(context);
        TagAliasBean tagAliasBean = this.tagAliasActionCache.get(Integer.valueOf(sequence2));
        if (tagAliasBean == null) {
            Toast.makeText(context, "get cache records failed!", 0).show();
            return;
        }
        if (jPushMessage.getErrorCode() == 0) {
            this.tagAliasActionCache.remove(Integer.valueOf(sequence2));
            Toast.makeText(context, getActionStr(tagAliasBean.action) + " alias success", 0).show();
            return;
        }
        String str = "Failed to " + getActionStr(tagAliasBean.action) + " alias, errorCode:" + jPushMessage.getErrorCode();
        if (RetryActionIfNeeded(jPushMessage.getErrorCode(), tagAliasBean)) {
            return;
        }
        Toast.makeText(context, str, 0).show();
    }

    public void onCheckTagOperatorResult(Context context, JPushMessage jPushMessage) {
        int sequence2 = jPushMessage.getSequence();
        jPushMessage.getCheckTag();
        init(context);
        TagAliasBean tagAliasBean = this.tagAliasActionCache.get(Integer.valueOf(sequence2));
        if (tagAliasBean == null) {
            Toast.makeText(context, "get cache records failed!", 0).show();
            return;
        }
        if (jPushMessage.getErrorCode() == 0) {
            tagAliasBean.toString();
            this.tagAliasActionCache.remove(Integer.valueOf(sequence2));
            Toast.makeText(context, getActionStr(tagAliasBean.action) + " tag " + jPushMessage.getCheckTag() + " bind state success,state:" + jPushMessage.getTagCheckStateResult(), 0).show();
            return;
        }
        String str = "Failed to " + getActionStr(tagAliasBean.action) + " tags, errorCode:" + jPushMessage.getErrorCode();
        if (RetryActionIfNeeded(jPushMessage.getErrorCode(), tagAliasBean)) {
            return;
        }
        Toast.makeText(context, str, 0).show();
    }

    public void onTagOperatorResult(Context context, JPushMessage jPushMessage) {
        if (jPushMessage.getErrorCode() != 0) {
            jPushMessage.getErrorCode();
            return;
        }
        int sequence2 = jPushMessage.getSequence();
        Objects.toString(jPushMessage.getTags());
        if (sequence2 != 2 && sequence2 == 111) {
            updateJPushTag(context, jPushMessage.getTags() != null && jPushMessage.getTags().contains(JPushConstant.TAG_ON_PROPERTY));
        }
    }

    public void put(int i, TagAliasBean tagAliasBean) {
        this.tagAliasActionCache.put(Integer.valueOf(i), tagAliasBean);
    }

    public TagAliasBean remove(int i) {
        return this.tagAliasActionCache.get(Integer.valueOf(i));
    }
}
