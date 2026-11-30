package com.disney.wdpro.glimmer.action;

import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.sensorsdata.sf.ui.view.UIProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerActionConstants {
    public static final GlimmerActionConstants INSTANCE = new GlimmerActionConstants();
    private static final String ACTION_BACK = "back";
    private static final String ACTION_CLOSE = UIProperty.action_type_close;
    private static final String ACTION_REMOVE_LANDING = "removeLandingPage";
    private static final String GRYO_SWITCH = "gyroSwitch";
    private static final String PLAY_VIDEO = "playVideo";
    private static final String GET_LANGUAGE = HybridActionConstants.ACTION_GET_LANGUAGE;
    private static final String GET_ACCESS_TOKEN = HybridActionConstants.ACTION_GET_ACCESS_TOKEN;
    private static final String NAVIGATE_TO_TEMPLATE_VIDEO = "navigateToTemplateVideo";
    private static final String NAVIGATE_TO_SHARE = "navigateToShare";
    private static final String NAVIGATE_TO_BINDING_TICKETS = "navigateToBindingTickets";
    private static final String NAVIGATE_TO_SYSTEM_ALBUM = "navigateToSystemAlbum";
    private static final String ROUTE_WITH_URL = HybridActionConstants.ACTION_ROUTE_WITH_URL;
    private static final String COCOS_ENGINE_COMPLETED = "cocosEngineCompleted";
    private static final String NATIVE_BASE_INFO = "getNativeBaseInfo";
    private static final String SET_STORAGE = HybridActionConstants.ACTION_SET_GLIMMER_STORAGE;
    private static final String GET_STORAGE = "getStorage";
    private static final String GET_STORAGE_AND_REMOVE = "getStorageAndRemove";
    private static final String LOGOUT = Constants.LOGOUT;
    private static final String GET_NOTIFICATION_STATUS = "getNotificationStatus";
    private static final String OPEN_UPLOAD_MEMORY_AUTH = "openUploadMemoryAuth";
    private static final String GET_DOWNLOAD_DIR = "getDownloadDir";
    private static final String GLIMMER_TRACKING = "glimmerTracking";
    private static final String PLAY_VIDEO_CALLBACK = "playVideo_c";
    private static final String GET_LANGUAGE_C = "getLanguage_c";
    private static final String GET_ACCESS_TOKEN_C = "getAccessToken_c";
    private static final String ROTATE_DATE_C = "rotateData_c";
    private static final String GET_USER_REGISATER_STATUS_C = "getUserRegisterStatus_c";
    private static final String NAVIGATION_STAR_SELECTION_C = "navigationStarSelection_c";
    private static final String NATIVE_BASE_INFO_C = "getNativeBaseInfo_c";
    private static final String APP_HIDE_C = "appHide_c";
    private static final String APP_SHOW_C = "appShow_c";
    private static final String GET_STORAGE_C = "getStorage_c";
    private static final String GET_STORAGE_AND_REMOVE_C = "getStorageAndRemove_c";
    private static final String NAVIGATE_TO_SHARE_C = "navigateToShare_c";
    private static final String NAVIGATE_TO_SYSTEM_ALBUM_C = "navigateToSystemAlbum_c";
    private static final String NAVIGATE_TO_BINDING_TICKETS_C = "navigateToBindingTickets_c";
    private static final String ON_BACK_PRESSED_C = "onBackPressed_c";
    private static final String GET_NOTIFICATION_STATUS_C = "getNotificationStatus_c";
    private static final String OPEN_UPLOAD_MEMORY_AUTH_C = "openUploadMemoryAuth_c";
    private static final String GET_DOWNLOAD_DIR_C = "getDownloadDir_c";
    private static final String NAVIGATE_TO_TEMPLATE_VIDEO_C = "navigateToTemplateVideo_c";

    private GlimmerActionConstants() {
    }

    public final String getACTION_BACK() {
        return ACTION_BACK;
    }

    public final String getACTION_CLOSE() {
        return ACTION_CLOSE;
    }

    public final String getACTION_REMOVE_LANDING() {
        return ACTION_REMOVE_LANDING;
    }

    public final String getAPP_HIDE_C() {
        return APP_HIDE_C;
    }

    public final String getAPP_SHOW_C() {
        return APP_SHOW_C;
    }

    public final String getCOCOS_ENGINE_COMPLETED() {
        return COCOS_ENGINE_COMPLETED;
    }

    public final String getGET_ACCESS_TOKEN() {
        return GET_ACCESS_TOKEN;
    }

    public final String getGET_ACCESS_TOKEN_C() {
        return GET_ACCESS_TOKEN_C;
    }

    public final String getGET_DOWNLOAD_DIR() {
        return GET_DOWNLOAD_DIR;
    }

    public final String getGET_DOWNLOAD_DIR_C() {
        return GET_DOWNLOAD_DIR_C;
    }

    public final String getGET_LANGUAGE() {
        return GET_LANGUAGE;
    }

    public final String getGET_LANGUAGE_C() {
        return GET_LANGUAGE_C;
    }

    public final String getGET_NOTIFICATION_STATUS() {
        return GET_NOTIFICATION_STATUS;
    }

    public final String getGET_NOTIFICATION_STATUS_C() {
        return GET_NOTIFICATION_STATUS_C;
    }

    public final String getGET_STORAGE() {
        return GET_STORAGE;
    }

    public final String getGET_STORAGE_AND_REMOVE() {
        return GET_STORAGE_AND_REMOVE;
    }

    public final String getGET_STORAGE_AND_REMOVE_C() {
        return GET_STORAGE_AND_REMOVE_C;
    }

    public final String getGET_STORAGE_C() {
        return GET_STORAGE_C;
    }

    public final String getGLIMMER_TRACKING() {
        return GLIMMER_TRACKING;
    }

    public final String getGRYO_SWITCH() {
        return GRYO_SWITCH;
    }

    public final String getLOGOUT() {
        return LOGOUT;
    }

    public final String getNATIVE_BASE_INFO() {
        return NATIVE_BASE_INFO;
    }

    public final String getNATIVE_BASE_INFO_C() {
        return NATIVE_BASE_INFO_C;
    }

    public final String getNAVIGATE_TO_BINDING_TICKETS() {
        return NAVIGATE_TO_BINDING_TICKETS;
    }

    public final String getNAVIGATE_TO_BINDING_TICKETS_C() {
        return NAVIGATE_TO_BINDING_TICKETS_C;
    }

    public final String getNAVIGATE_TO_SHARE() {
        return NAVIGATE_TO_SHARE;
    }

    public final String getNAVIGATE_TO_SHARE_C() {
        return NAVIGATE_TO_SHARE_C;
    }

    public final String getNAVIGATE_TO_SYSTEM_ALBUM() {
        return NAVIGATE_TO_SYSTEM_ALBUM;
    }

    public final String getNAVIGATE_TO_SYSTEM_ALBUM_C() {
        return NAVIGATE_TO_SYSTEM_ALBUM_C;
    }

    public final String getNAVIGATE_TO_TEMPLATE_VIDEO() {
        return NAVIGATE_TO_TEMPLATE_VIDEO;
    }

    public final String getNAVIGATE_TO_TEMPLATE_VIDEO_C() {
        return NAVIGATE_TO_TEMPLATE_VIDEO_C;
    }

    public final String getNAVIGATION_STAR_SELECTION_C() {
        return NAVIGATION_STAR_SELECTION_C;
    }

    public final String getON_BACK_PRESSED_C() {
        return ON_BACK_PRESSED_C;
    }

    public final String getOPEN_UPLOAD_MEMORY_AUTH() {
        return OPEN_UPLOAD_MEMORY_AUTH;
    }

    public final String getOPEN_UPLOAD_MEMORY_AUTH_C() {
        return OPEN_UPLOAD_MEMORY_AUTH_C;
    }

    public final String getPLAY_VIDEO() {
        return PLAY_VIDEO;
    }

    public final String getPLAY_VIDEO_CALLBACK() {
        return PLAY_VIDEO_CALLBACK;
    }

    public final String getROTATE_DATE_C() {
        return ROTATE_DATE_C;
    }

    public final String getROUTE_WITH_URL() {
        return ROUTE_WITH_URL;
    }

    public final String getSET_STORAGE() {
        return SET_STORAGE;
    }
}
