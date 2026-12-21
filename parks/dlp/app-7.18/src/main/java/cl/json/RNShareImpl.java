package cl.json;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.work.impl.WorkDatabaseVersions;
import cl.json.social.DiscordShare;
import cl.json.social.EmailShare;
import cl.json.social.FacebookPagesManagerShare;
import cl.json.social.FacebookShare;
import cl.json.social.FacebookStoriesShare;
import cl.json.social.GenericShare;
import cl.json.social.GooglePlusShare;
import cl.json.social.InstagramShare;
import cl.json.social.InstagramStoriesShare;
import cl.json.social.LinkedinShare;
import cl.json.social.MessengerShare;
import cl.json.social.PinterestShare;
import cl.json.social.SMSShare;
import cl.json.social.ShareIntent;
import cl.json.social.SnapChatShare;
import cl.json.social.TargetChosenReceiver;
import cl.json.social.TelegramShare;
import cl.json.social.TwitterShare;
import cl.json.social.ViberShare;
import cl.json.social.WhatsAppBusinessShare;
import cl.json.social.WhatsAppShare;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class RNShareImpl implements ActivityEventListener {
    public static final String NAME = "RNShare";
    static ReactApplicationContext RCTContext = null;
    public static final int SHARE_REQUEST_CODE = 16845;

    public void onNewIntent(Intent intent) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 16845) {
            if (i2 == 0) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("success", false);
                writableMapCreateMap.putString("message", "CANCELED");
                TargetChosenReceiver.callbackResolve(writableMapCreateMap);
                return;
            }
            if (i2 == -1) {
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putBoolean("success", true);
                TargetChosenReceiver.callbackResolve(writableMapCreateMap2);
            }
        }
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        onActivityResult(i, i2, intent);
    }

    private enum SHARES {
        facebook,
        facebookstories,
        generic,
        pagesmanager,
        twitter,
        whatsapp,
        whatsappbusiness,
        instagram,
        instagramstories,
        googleplus,
        email,
        pinterest,
        messenger,
        snapchat,
        sms,
        linkedin,
        telegram,
        viber,
        discord;

        public static ShareIntent getShareClass(String str, ReactApplicationContext reactApplicationContext) {
            switch (valueOf(str).ordinal()) {
                case 0:
                    return new FacebookShare(reactApplicationContext);
                case 1:
                    return new FacebookStoriesShare(reactApplicationContext);
                case 2:
                    return new GenericShare(reactApplicationContext);
                case 3:
                    return new FacebookPagesManagerShare(reactApplicationContext);
                case 4:
                    return new TwitterShare(reactApplicationContext);
                case 5:
                    return new WhatsAppShare(reactApplicationContext);
                case 6:
                    return new WhatsAppBusinessShare(reactApplicationContext);
                case 7:
                    return new InstagramShare(reactApplicationContext);
                case 8:
                    return new InstagramStoriesShare(reactApplicationContext);
                case 9:
                    return new GooglePlusShare(reactApplicationContext);
                case 10:
                    return new EmailShare(reactApplicationContext);
                case 11:
                    return new PinterestShare(reactApplicationContext);
                case 12:
                    return new MessengerShare(reactApplicationContext);
                case 13:
                    return new SnapChatShare(reactApplicationContext);
                case 14:
                    return new SMSShare(reactApplicationContext);
                case 15:
                    return new LinkedinShare(reactApplicationContext);
                case 16:
                    return new TelegramShare(reactApplicationContext);
                case WorkDatabaseVersions.VERSION_17 /* 17 */:
                    return new ViberShare(reactApplicationContext);
                case WorkDatabaseVersions.VERSION_18 /* 18 */:
                    return new DiscordShare(reactApplicationContext);
                default:
                    return null;
            }
        }
    }

    public RNShareImpl(ReactApplicationContext reactApplicationContext) {
        RCTContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        for (SHARES shares : SHARES.values()) {
            map.put(shares.toString().toUpperCase(Locale.ROOT), shares.toString());
        }
        return map;
    }

    public void open(ReadableMap readableMap, Promise promise) {
        TargetChosenReceiver.registerCallbacks(promise);
        try {
            new GenericShare(RCTContext).open(readableMap);
        } catch (ActivityNotFoundException e) {
            Log.e("RNShare", e.getMessage());
            e.printStackTrace(System.out);
            TargetChosenReceiver.callbackReject("not_available");
        } catch (Exception e2) {
            Log.e("RNShare", e2.getMessage());
            e2.printStackTrace(System.out);
            TargetChosenReceiver.callbackReject(e2.getMessage());
        }
    }

    public void shareSingle(ReadableMap readableMap, Promise promise) {
        TargetChosenReceiver.registerCallbacks(promise);
        if (ShareIntent.hasValidKey("social", readableMap)) {
            try {
                ShareIntent shareClass = SHARES.getShareClass(readableMap.getString("social"), RCTContext);
                if (shareClass != null) {
                    shareClass.open(readableMap);
                    return;
                }
                throw new ActivityNotFoundException("Invalid share activity");
            } catch (ActivityNotFoundException e) {
                Log.e("RNShare", e.getMessage());
                e.printStackTrace(System.out);
                TargetChosenReceiver.callbackReject(e.getMessage());
                return;
            } catch (Exception e2) {
                Log.e("RNShare", e2.getMessage());
                e2.printStackTrace(System.out);
                TargetChosenReceiver.callbackReject(e2.getMessage());
                return;
            }
        }
        TargetChosenReceiver.callbackReject("key 'social' missing in options");
    }

    public void isPackageInstalled(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(ShareIntent.isPackageInstalled(str, RCTContext)));
        } catch (Exception e) {
            Log.e("RNShare", e.getMessage());
            promise.reject(e.getMessage());
        }
    }

    public void isBase64File(String str, Promise promise) {
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme != null && scheme.equals("data")) {
                promise.resolve(Boolean.TRUE);
            } else {
                promise.resolve(Boolean.FALSE);
            }
        } catch (Exception e) {
            Log.e("RNShare", e.getMessage());
            e.printStackTrace(System.out);
            promise.reject(e.getMessage());
        }
    }
}
