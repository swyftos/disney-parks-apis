package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n36 extends sm1 {
    public static final int AB_ADS_MANAGER_ALLOCATION_LOG_EVENT_FIELD_NUMBER = 471;
    public static final int AB_ADS_MANAGER_ALLOCATION_LOG_EVENT_SHADOW_FIELD_NUMBER = 473;
    public static final int AB_ADS_MANAGER_LOG_EVENT_FIELD_NUMBER = 324;
    public static final int AB_ADS_MANAGER_LOG_EVENT_SHADOW_FIELD_NUMBER = 325;
    public static final int AB_ARES_SERVER_EVENT_FIELD_NUMBER = 535;
    public static final int AB_DEVICE_TRIGGER_FIELD_NUMBER = 414;
    public static final int AB_DEVICE_TRIGGER_SHADOW_FIELD_NUMBER = 413;
    public static final int AB_MISCHIEF_SERVER_EVENT_FIELD_NUMBER = 525;
    public static final int AB_USER_TRIGGER_FAKE_FIELD_NUMBER = 223;
    public static final int AB_USER_TRIGGER_FIELD_NUMBER = 4;
    public static final int AB_USER_TRIGGER_SHADOW_FIELD_NUMBER = 326;
    public static final int AB_WEB_PLATFORM_ALLOCATION_EVENT_FIELD_NUMBER = 472;
    public static final int AB_WEB_PLATFORM_ALLOCATION_EVENT_SHADOW_FIELD_NUMBER = 470;
    public static final int AB_WEB_PLATFORM_SERVER_TRIGGER_FIELD_NUMBER = 281;
    public static final int AB_WEB_PLATFORM_SERVER_TRIGGER_SHADOW_FIELD_NUMBER = 328;
    public static final int AB_WEB_USER_EVENT_FIELD_NUMBER = 322;
    public static final int AB_WEB_USER_EVENT_SHADOW_FIELD_NUMBER = 327;
    public static final int ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER = 65;
    public static final int ACQUISITION_PLATFORM_SHORTLINK_CLICK_FIELD_NUMBER = 447;
    public static final int ACQUISITION_PLATFORM_SHORTLINK_PREVIEW_FIELD_NUMBER = 448;
    public static final int ACTIONMOJI_MISMATCH_EVENT_FIELD_NUMBER = 321;
    public static final int ALL_UPDATES_FIELD_NUMBER = 1;
    public static final int APP_APPLICATION_LOGIN_FAILURE_SERVER_EVENT_FIELD_NUMBER = 276;
    public static final int APP_LOGIN_ATTEMPT_FIELD_NUMBER = 584;
    public static final int APP_REGISTER_ANSWER_CHALLENGE_ATTEMPT_FIELD_NUMBER = 603;
    public static final int ARES_ADD_TO_CART_FIELD_NUMBER = 567;
    public static final int ARES_CONVERSIONS_FIELD_NUMBER = 489;
    public static final int ARES_CTA_CLICK_FIELD_NUMBER = 520;
    public static final int ARES_CTA_RENDER_FIELD_NUMBER = 521;
    public static final int ARES_ENGAGEMENTS_FIELD_NUMBER = 493;
    public static final int ARES_FEATURE_ENTRY_FIELD_NUMBER = 501;
    public static final int ARES_FEATURE_EXIT_FIELD_NUMBER = 496;
    public static final int ARES_FIT_RECOMMENDATION_FIELD_NUMBER = 523;
    public static final int ARES_MIRROR_NETWORK_SAMPLE_FIELD_NUMBER = 566;
    public static final int ARES_PHOTOSHOOT_CAPTURE_FIELD_NUMBER = 516;
    public static final int ARES_PRODUCT_APPLY_FIELD_NUMBER = 490;
    public static final int ARES_PRODUCT_IMPRESSION_FIELD_NUMBER = 494;
    public static final int ARES_PRODUCT_LOAD_FIELD_NUMBER = 522;
    public static final int ARES_PRODUCT_TAP_FIELD_NUMBER = 515;
    public static final int ARES_PRODUCT_VIEW_TIME_FIELD_NUMBER = 504;
    public static final int ARES_PURCHASE_COMPLETE_FIELD_NUMBER = 503;
    public static final int ARES_SESSION_CREATED_FIELD_NUMBER = 495;
    public static final int ARES_SESSION_TERMINATED_FIELD_NUMBER = 502;
    public static final int ARES_TRY_ON_CAPTURE_FIELD_NUMBER = 500;
    public static final int ARES_TRY_ON_REDO_FIELD_NUMBER = 498;
    public static final int ARES_TRY_ON_SAVE_FIELD_NUMBER = 491;
    public static final int ARES_TRY_ON_SHARE_FIELD_NUMBER = 497;
    public static final int ARES_UPLOAD_PHOTO_END_FIELD_NUMBER = 488;
    public static final int ARES_UPLOAD_PHOTO_START_FIELD_NUMBER = 487;
    public static final int ASR_SERVER_LENS_SESSION_FIELD_NUMBER = 453;
    public static final int AUTHENTICATION_SERVER_EVENT_FIELD_NUMBER = 445;
    public static final int AUTHZ_GATEWAY_REQUEST_RESULT_FIELD_NUMBER = 528;
    public static final int AUTH_SESSION_END_SERVER_FIELD_NUMBER = 468;
    public static final int AUTH_SESSION_INITIATED_SERVER_FIELD_NUMBER = 467;
    public static final int AUTH_SESSION_SECURITY_REPUTATION_UPDATE_FIELD_NUMBER = 529;
    public static final int AUTO_CORRECT_EMAIL_FIELD_NUMBER = 594;
    public static final int BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER = 231;
    public static final int BITMOJI_APP_ACCOUNT_PHONE_EVENT_FIELD_NUMBER = 230;
    public static final int BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER = 179;
    public static final int BITMOJI_APP_AVATAR_BUILDER_AVATAR_EXIT_FIELD_NUMBER = 171;
    public static final int BITMOJI_APP_AVATAR_BUILDER_AVATAR_LAUNCH_FIELD_NUMBER = 174;
    public static final int BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_ATTEMPT_FIELD_NUMBER = 283;
    public static final int BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FIELD_NUMBER = 178;
    public static final int BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER = 208;
    public static final int BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER = 176;
    public static final int BITMOJI_APP_AVATAR_BUILDER_GENDER_SELECT_FIELD_NUMBER = 173;
    public static final int BITMOJI_APP_AVATAR_BUILDER_GENDER_VIEW_FIELD_NUMBER = 175;
    public static final int BITMOJI_APP_AVATAR_BUILDER_MIRROR_PREDICT_FIELD_NUMBER = 177;
    public static final int BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER = 216;
    public static final int BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER = 215;
    public static final int BITMOJI_APP_AVATAR_BUILDER_PAGE_VIEW_FIELD_NUMBER = 295;
    public static final int BITMOJI_APP_AVATAR_BUILDER_SELFIE_ACTION_FIELD_NUMBER = 172;
    public static final int BITMOJI_APP_AVATAR_TRAIT_ACTION_FIELD_NUMBER = 274;
    public static final int BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER = 157;
    public static final int BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER = 146;
    public static final int BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER = 164;
    public static final int BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER = 155;
    public static final int BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER = 161;
    public static final int BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER = 149;
    public static final int BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER = 147;
    public static final int BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER = 142;
    public static final int BITMOJI_APP_CLOSE_FIELD_NUMBER = 118;
    public static final int BITMOJI_APP_CONTACT_FRIENDMOJI_EVENT_FIELD_NUMBER = 246;
    public static final int BITMOJI_APP_CONTENT_PROVIDER_EVENT_FIELD_NUMBER = 185;
    public static final int BITMOJI_APP_DIRECT_AUTH_EVENT_FIELD_NUMBER = 268;
    public static final int BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER = 184;
    public static final int BITMOJI_APP_DOWNLOAD_LATENCY_FIELD_NUMBER = 183;
    public static final int BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER = 158;
    public static final int BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER = 140;
    public static final int BITMOJI_APP_FRIENDMOJI_FRIEND_PICKER_EVENT_FIELD_NUMBER = 245;
    public static final int BITMOJI_APP_FRIENDMOJI_ONBOARDING_EVENT_FIELD_NUMBER = 244;
    public static final int BITMOJI_APP_FRIEND_PERMISSIONS_ACCEPT_FIELD_NUMBER = 212;
    public static final int BITMOJI_APP_FRIEND_PERMISSIONS_OPEN_FIELD_NUMBER = 198;
    public static final int BITMOJI_APP_FRIEND_PICKER_ADD_FRIENDS_TAP_FIELD_NUMBER = 209;
    public static final int BITMOJI_APP_FRIEND_PICKER_DISMISS_FIELD_NUMBER = 196;
    public static final int BITMOJI_APP_FRIEND_PICKER_FRIEND_SELECT_FIELD_NUMBER = 199;
    public static final int BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER = 192;
    public static final int BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER = 200;
    public static final int BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER = 211;
    public static final int BITMOJI_APP_INSTALL_ATTRIBUTION_EVENT_FIELD_NUMBER = 272;
    public static final int BITMOJI_APP_KEYBOARD_EMOJI_SELECT_FIELD_NUMBER = 197;
    public static final int BITMOJI_APP_KEYBOARD_ENABLE_FULL_ACCESS_FIELD_NUMBER = 201;
    public static final int BITMOJI_APP_KEYBOARD_EVENT_FIELD_NUMBER = 269;
    public static final int BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER = 270;
    public static final int BITMOJI_APP_KEYBOARD_ONBOARDING_PAGE_EVENT_FIELD_NUMBER = 205;
    public static final int BITMOJI_APP_KEYBOARD_OPEN_EMOJI_PICKER_FIELD_NUMBER = 206;
    public static final int BITMOJI_APP_KEYBOARD_SEND_TEXT_FIELD_NUMBER = 193;
    public static final int BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER = 202;
    public static final int BITMOJI_APP_NAVIGATION_BUTTON_TAP_FIELD_NUMBER = 204;
    public static final int BITMOJI_APP_NOTIFICATION_EVENT_FIELD_NUMBER = 221;
    public static final int BITMOJI_APP_OPEN_FIELD_NUMBER = 80;
    public static final int BITMOJI_APP_PERCEIVED_OPEN_FIELD_NUMBER = 182;
    public static final int BITMOJI_APP_REGISTRATION_EVENT_FIELD_NUMBER = 300;
    public static final int BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER = 163;
    public static final int BITMOJI_APP_SEND_FRIENDMOJI_INVITE_EVENT_FIELD_NUMBER = 247;
    public static final int BITMOJI_APP_SETTINGS_CONTACTS_EVENT_FIELD_NUMBER = 248;
    public static final int BITMOJI_APP_SHARE_FIELD_NUMBER = 83;
    public static final int BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER = 256;
    public static final int BITMOJI_APP_SHOP_CONFIRM_CUSTOMIZATIONS_FIELD_NUMBER = 195;
    public static final int BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER = 210;
    public static final int BITMOJI_APP_SHOP_PRODUCT_SELECT_FIELD_NUMBER = 207;
    public static final int BITMOJI_APP_SNAPCHAT_LINKAGE_FIELD_NUMBER = 275;
    public static final int BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER = 137;
    public static final int BITMOJI_APP_STICKER_IMPRESSION_FIELD_NUMBER = 222;
    public static final int BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER = 136;
    public static final int BITMOJI_APP_STICKER_PICKER_VIEW_MORE_TAP_FIELD_NUMBER = 257;
    public static final int BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER = 138;
    public static final int BITMOJI_APP_STICKER_SEARCH_FIELD_NUMBER = 84;
    public static final int BITMOJI_APP_STICKER_SEARCH_READY_FIELD_NUMBER = 323;
    public static final int BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER = 220;
    public static final int BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER = 139;
    public static final int BITMOJI_APP_S_C_LOGIN_MONO_USER_LOGIN_SUCCESS_FIELD_NUMBER = 167;
    public static final int BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER = 159;
    public static final int BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER = 165;
    public static final int BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER = 143;
    public static final int BITMOJI_KIT_CREATE_AVATAR_TAP_FIELD_NUMBER = 36;
    public static final int BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER = 39;
    public static final int BITMOJI_KIT_PREVIEW_ICON_CHANGE_FIELD_NUMBER = 77;
    public static final int BITMOJI_KIT_SEARCH_FIELD_NUMBER = 33;
    public static final int BITMOJI_KIT_SHARE_FIELD_NUMBER = 32;
    public static final int BITMOJI_KIT_SNAPCHAT_LINK_SUCCESS_FIELD_NUMBER = 35;
    public static final int BITMOJI_KIT_SNAPCHAT_LINK_TAP_FIELD_NUMBER = 34;
    public static final int BITMOJI_KIT_STICKER_PICKER_CLOSE_FIELD_NUMBER = 31;
    public static final int BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER = 73;
    public static final int BITMOJI_KIT_STICKER_PICKER_OPEN_FIELD_NUMBER = 30;
    public static final int BLOOPS_STORY_SNAP_POST_SERVER_FIELD_NUMBER = 483;
    public static final int CAMERA_KIT_ADJUSTMENT_APPLIED_FIELD_NUMBER = 393;
    public static final int CAMERA_KIT_ADJUSTMENT_CHANGED_FIELD_NUMBER = 394;
    public static final int CAMERA_KIT_ADJUSTMENT_REMOVED_FIELD_NUMBER = 395;
    public static final int CAMERA_KIT_API_ACCESS_FIELD_NUMBER = 456;
    public static final int CAMERA_KIT_ASSET_DOWNLOAD_FIELD_NUMBER = 235;
    public static final int CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER = 242;
    public static final int CAMERA_KIT_CONNECTED_LENSES_END_FIELD_NUMBER = 398;
    public static final int CAMERA_KIT_CONNECTED_LENSES_FAILED_FIELD_NUMBER = 399;
    public static final int CAMERA_KIT_CONNECTED_LENSES_JOIN_FIELD_NUMBER = 400;
    public static final int CAMERA_KIT_CONNECTED_LENSES_MODAL_RESULT_FIELD_NUMBER = 450;
    public static final int CAMERA_KIT_CONNECTED_LENSES_MODAL_SHOWN_FIELD_NUMBER = 449;
    public static final int CAMERA_KIT_EXCEPTION_FIELD_NUMBER = 233;
    public static final int CAMERA_KIT_EXTENSION_EVENT_STUB_FIELD_NUMBER = 307;
    public static final int CAMERA_KIT_LEGAL_PROMPT_FIELD_NUMBER = 484;
    public static final int CAMERA_KIT_LENS_ANALYTICS_FIELD_NUMBER = 626;
    public static final int CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER = 240;
    public static final int CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER = 241;
    public static final int CAMERA_KIT_LENS_SPIN_FIELD_NUMBER = 234;
    public static final int CAMERA_KIT_LENS_SWIPE_FIELD_NUMBER = 239;
    public static final int CAMERA_KIT_POSSIBLE_LENS_CRASH_FIELD_NUMBER = 236;
    public static final int CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER = 238;
    public static final int CAMERA_KIT_SESSION_FIELD_NUMBER = 266;
    public static final int CAMERA_KIT_SNAP_CREATE_FIELD_NUMBER = 237;
    public static final int CAMERA_KIT_WEB_BENCHMARK_COMPLETE_FIELD_NUMBER = 478;
    public static final int CAMERA_KIT_WEB_LENS_SWIPE_FIELD_NUMBER = 477;
    public static final int CAMPAIGN_PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER = 69;
    public static final int CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER = 67;
    public static final int CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER = 68;
    public static final int CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER = 214;
    public static final int CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER = 66;
    public static final int CANVAS_API_AGE_GATE_QUERY_FIELD_NUMBER = 288;
    public static final int CANVAS_API_BASIC_DATA_QUERY_FIELD_NUMBER = 337;
    public static final int CANVAS_API_CONNECTION_API_QUERY_FIELD_NUMBER = 289;
    public static final int CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER = 320;
    public static final int CANVAS_API_PRIVATE_COMPONENTS_API_QUERY_FIELD_NUMBER = 385;
    public static final int CANVAS_API_STICKER_KIT_QUERY_FIELD_NUMBER = 306;
    public static final int CANVAS_CUSTOM_NOTIFICATION_STATUS_FIELD_NUMBER = 277;
    public static final int CHAT_MERLIN_FEEDBACK_REQUEST_FIELD_NUMBER = 549;
    public static final int CHEERIOS_CAPTURE_ERROR_FIELD_NUMBER = 371;
    public static final int CHEERIOS_CAPTURE_START_FIELD_NUMBER = 369;
    public static final int CHEERIOS_CAPTURE_SUCCESS_FIELD_NUMBER = 367;
    public static final int CHEERIOS_DEVICE_BOOT_FIELD_NUMBER = 374;
    public static final int CHEERIOS_FLIGHT_COLLISION_FIELD_NUMBER = 357;
    public static final int CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER = 360;
    public static final int CHEERIOS_FLIGHT_ERROR_FIELD_NUMBER = 379;
    public static final int CHEERIOS_FLIGHT_MODE_SELECTION_FIELD_NUMBER = 373;
    public static final int CHEERIOS_FLIGHT_OOC_FIELD_NUMBER = 378;
    public static final int CHEERIOS_FLIGHT_PATH_END_FIELD_NUMBER = 361;
    public static final int CHEERIOS_FLIGHT_PATH_REST_FIELD_NUMBER = 359;
    public static final int CHEERIOS_FLIGHT_PATH_START_FIELD_NUMBER = 354;
    public static final int CHEERIOS_FLIGHT_RETURN_FIELD_NUMBER = 364;
    public static final int CHEERIOS_FLIGHT_START_FIELD_NUMBER = 363;
    public static final int CHEERIOS_FLIGHT_WARNING_FIELD_NUMBER = 377;
    public static final int CHEERIOS_FW_CRASH_FIELD_NUMBER = 356;
    public static final int CHEERIOS_FW_UPDATE_ERROR_FIELD_NUMBER = 358;
    public static final int CHEERIOS_FW_UPDATE_START_FIELD_NUMBER = 370;
    public static final int CHEERIOS_FW_UPDATE_SUCCESS_FIELD_NUMBER = 355;
    public static final int CHEERIOS_LANDING_FAILURE_FIELD_NUMBER = 350;
    public static final int CHEERIOS_LANDING_START_FIELD_NUMBER = 376;
    public static final int CHEERIOS_LANDING_SUCCESS_FIELD_NUMBER = 365;
    public static final int CHEERIOS_STABILIZE_FAILURE_FIELD_NUMBER = 353;
    public static final int CHEERIOS_STABILIZE_START_FIELD_NUMBER = 362;
    public static final int CHEERIOS_STABILIZE_SUCCESS_FIELD_NUMBER = 372;
    public static final int CHEERIOS_SUBJECT_LOCK_FAILURE_FIELD_NUMBER = 368;
    public static final int CHEERIOS_SUBJECT_LOCK_START_FIELD_NUMBER = 366;
    public static final int CHEERIOS_SUBJECT_LOCK_SUCCESS_FIELD_NUMBER = 352;
    public static final int CHEERIOS_TAKE_OFF_FAILURE_FIELD_NUMBER = 351;
    public static final int CHEERIOS_TAKE_OFF_FIELD_NUMBER = 375;
    public static final int COF_ETAG_LOG_EVENT_FIELD_NUMBER = 344;
    public static final int COGNAC_FEED_CREATE_FIELD_NUMBER = 336;
    public static final int COGNAC_FEED_REVOKE_FIELD_NUMBER = 335;
    public static final int COGNAC_TRAY_SERVER_FEED_FIELD_NUMBER = 446;
    public static final int COMMERCE_SHOPPING_LINK_IMPRESSION_EVENT_FIELD_NUMBER = 425;
    public static final int COMMUNITIES_STATUS_UPDATE_FIELD_NUMBER = 451;
    public static final int CONFIRM_EMAIL_EVENT_FIELD_NUMBER = 543;
    public static final int CONTACT_BOOK_SERVER_DEBUG_FIELD_NUMBER = 405;
    public static final int CONTACT_SYNC_ENABLED_FIELD_NUMBER = 507;
    public static final int COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER = 576;
    public static final int COUNTDOWN_INFORMATION_EVENT_SERVER_FIELD_NUMBER = 578;
    public static final int COUNTDOWN_START_EVENT_SERVER_FIELD_NUMBER = 577;
    public static final int COUNTDOWN_UNIFIED_EVENT_SERVER_FIELD_NUMBER = 583;
    public static final int CREATE_THIRD_PARTY_ACCESS_FIELD_NUMBER = 570;
    public static final int CREATE_WEB_SESSION_FIELD_NUMBER = 597;
    public static final int CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER = 133;
    public static final int CREATIVE_KIT_SHARE_COMPLETE_FIELD_NUMBER = 29;
    public static final int CREATIVE_KIT_SHARE_START_FIELD_NUMBER = 28;
    public static final int CREATIVE_KIT_WEB_SCAN_PAGE_OPEN_FIELD_NUMBER = 294;
    public static final int CREATIVE_TOOLS_T_T_S_REQUEST_RECEIVE_FIELD_NUMBER = 387;
    public static final int CREATOR_MARKETPLACE_UPSELL_CTA_FIELD_NUMBER = 292;
    public static final int CUSTOM_PETS_SERVER_EVENT_FIELD_NUMBER = 586;
    public static final int DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER = 131;
    public static final int DAM_ASSET_PROCESSING_EVENT_FIELD_NUMBER = 562;
    public static final int DATA_REWARD_STATUS_FIELD_NUMBER = 243;
    private static final n36 DEFAULT_INSTANCE;
    public static final int DELETE_THIRD_PARTY_ACCESS_FIELD_NUMBER = 569;
    public static final int DEVICE_I_D_SURVEY_SERVER_EVENT_FIELD_NUMBER = 556;
    public static final int DEVICE_TOKEN_EVENT_FIELD_NUMBER = 119;
    public static final int DIRECT_SNAP_VIEW_SERVER_FIELD_NUMBER = 3;
    public static final int DUMMY_SERVER_EVENT_FIELD_NUMBER = 305;
    public static final int DUPLEX_NOTIFICATION_FAILURE_FIELD_NUMBER = 613;
    public static final int DUPLEX_NOTIFICATION_SUCCESS_FIELD_NUMBER = 614;
    public static final int D_M_D_USER_ACTION_EVENT_FIELD_NUMBER = 517;
    public static final int EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER = 58;
    public static final int EXAMPLE_BLIZZARD_SERVER_EVENT_FIELD_NUMBER = 454;
    public static final int E_U_L_A_KIT_USER_ACCEPT_TERMS_FIELD_NUMBER = 383;
    public static final int FAMILY_CENTER_STATUS_FIELD_NUMBER = 441;
    public static final int FIDELIUS_KEY_MISSING_ON_MESSAGE_FIELD_NUMBER = 624;
    public static final int FIDELIUS_SERVER_INIT_FIELD_NUMBER = 574;
    public static final int FIND_FRIENDS_EVENT_FIELD_NUMBER = 70;
    public static final int FRIEND_ACTION_EVENT_FIELD_NUMBER = 75;
    public static final int FRIEND_NOTIFICATION_EVENT_FIELD_NUMBER = 384;
    public static final int FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER = 82;
    public static final int FRIEND_STORIES_RANKING_USER_FEATURES_FIELD_NUMBER = 81;
    public static final int FRIEND_SUGGESTION_REQUEST_EVENT_FIELD_NUMBER = 607;
    public static final int FRIEND_SUGGESTION_TIMESTAMP_UPDATE_EVENT_FIELD_NUMBER = 605;
    public static final int GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER = 40;
    public static final int GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER = 41;
    public static final int GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER = 135;
    public static final int GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER = 134;
    public static final int GENERATION_RESULT_FIELD_NUMBER = 564;
    public static final int GROUP_STREAK_SERVER_EVENT_FIELD_NUMBER = 579;
    public static final int GROWTH_TRANSACTIONAL_EVENT_FIELD_NUMBER = 580;
    public static final int HOSTING_STORAGE_DELETE_EVENT_FIELD_NUMBER = 349;
    public static final int HOSTING_STORAGE_READ_EVENT_FIELD_NUMBER = 348;
    public static final int HOSTING_STORAGE_WRITE_EVENT_FIELD_NUMBER = 347;
    public static final int INCOMING_FRIEND_SYNC_EVENT_FIELD_NUMBER = 623;
    public static final int INVITE_KIT_GAME_INVITE_ACCEPTED_FIELD_NUMBER = 437;
    public static final int INVITE_KIT_GAME_INVITE_SEND_START_FIELD_NUMBER = 438;
    public static final int INVITE_KIT_PROFILE_SHARE_ACCEPTED_FIELD_NUMBER = 436;
    public static final int INVITE_KIT_PROFILE_SHARE_SEND_START_FIELD_NUMBER = 439;
    public static final int JANUS_EMAIL_CONVERSION_EVENT_FIELD_NUMBER = 587;
    public static final int JANUS_SEND_EMAIL_ATTEMPT_EVENT_FIELD_NUMBER = 588;
    public static final int KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER = 443;
    public static final int KIT_APP_APPLICATION_OPEN_FIELD_NUMBER = 442;
    public static final int KIT_ERROR_EVENT_FIELD_NUMBER = 267;
    public static final int KIT_HEARTBEAT_FIELD_NUMBER = 76;
    public static final int LANGUAGE_DETECTION_RESPONSE_FIELD_NUMBER = 392;
    public static final int LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER = 54;
    public static final int LENSSTUDIO_ASSETLIBRARY_ACTION_FIELD_NUMBER = 380;
    public static final int LENSSTUDIO_ASSETLIBRARY_CATEGORY_SELECT_FIELD_NUMBER = 260;
    public static final int LENSSTUDIO_ASSETLIBRARY_IMPORT_FIELD_NUMBER = 261;
    public static final int LENSSTUDIO_ASSETLIBRARY_OPEN_FIELD_NUMBER = 262;
    public static final int LENSSTUDIO_ASSETLIBRARY_SEARCH_FIELD_NUMBER = 512;
    public static final int LENSSTUDIO_ASSET_PACKAGE_ACTION_FIELD_NUMBER = 615;
    public static final int LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER = 50;
    public static final int LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER = 49;
    public static final int LENSSTUDIO_CUSTOM_COMPONENT_ACTION_FIELD_NUMBER = 548;
    public static final int LENSSTUDIO_DIALOG_CLOSE_FIELD_NUMBER = 617;
    public static final int LENSSTUDIO_DIALOG_OPEN_FIELD_NUMBER = 620;
    public static final int LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER = 48;
    public static final int LENSSTUDIO_FILEPERMISSIONS_FOLDER_FIELD_NUMBER = 116;
    public static final int LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER = 117;
    public static final int LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER = 44;
    public static final int LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER = 45;
    public static final int LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER = 194;
    public static final int LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER = 47;
    public static final int LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER = 251;
    public static final int LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER = 254;
    public static final int LENSSTUDIO_MYLENSES_ADJUST_FIELD_NUMBER = 258;
    public static final int LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER = 51;
    public static final int LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER = 55;
    public static final int LENSSTUDIO_MYLENSES_UPDATE_FIELD_NUMBER = 259;
    public static final int LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER = 125;
    public static final int LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER = 129;
    public static final int LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER = 126;
    public static final int LENSSTUDIO_OVERLAY_HIDE_FIELD_NUMBER = 618;
    public static final int LENSSTUDIO_OVERLAY_SHOW_FIELD_NUMBER = 619;
    public static final int LENSSTUDIO_PANEL_OPEN_FIELD_NUMBER = 213;
    public static final int LENSSTUDIO_PREVIEW_DEVICE_SIMULATION_SELECT_FIELD_NUMBER = 457;
    public static final int LENSSTUDIO_PROFILER_ACTION_FIELD_NUMBER = 621;
    public static final int LENSSTUDIO_RESOURCE_EXTERNALEDITOR_FIELD_NUMBER = 203;
    public static final int LENSSTUDIO_SCRIPTNODE_ADD_FIELD_NUMBER = 253;
    public static final int LENSSTUDIO_SCRIPTNODE_FAVORITE_FIELD_NUMBER = 252;
    public static final int LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER = 124;
    public static final int LENSSTUDIO_STARTSCREEN_GUIDE_CLICK_ACTION_FIELD_NUMBER = 510;
    public static final int LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER = 127;
    public static final int LENSSTUDIO_STARTSCREEN_SECTION_FILTER_ACTION_FIELD_NUMBER = 511;
    public static final int LENSSTUDIO_STARTSCREEN_VIDEO_CLICK_ACTION_FIELD_NUMBER = 509;
    public static final int LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER = 128;
    public static final int LENSSTUDIO_SUBMIT_STARTED_FIELD_NUMBER = 481;
    public static final int LENSSTUDIO_SUBMIT_STATUS_FIELD_NUMBER = 482;
    public static final int LENSSTUDIO_SYSTEM_REQUIREMENTS_FAILED_FIELD_NUMBER = 611;
    public static final int LENSSTUDIO_TEMPLATE_LOADFAILED_FIELD_NUMBER = 290;
    public static final int LENSSTUDIO_TOOLTIP_LEARN_MORE_OPEN_FIELD_NUMBER = 458;
    public static final int LENSSTUDIO_TOOLTIP_OPEN_FIELD_NUMBER = 459;
    public static final int LENSSTUDIO_URL_OPEN_FIELD_NUMBER = 57;
    public static final int LENS_STUDIO_APP_QUIT_FIELD_NUMBER = 7;
    public static final int LENS_STUDIO_APP_START_FIELD_NUMBER = 6;
    public static final int LENS_STUDIO_COMP_ADD_FIELD_NUMBER = 16;
    public static final int LENS_STUDIO_DOC_CLOSE_FIELD_NUMBER = 11;
    public static final int LENS_STUDIO_DOC_FROM_TEMPLATE_FIELD_NUMBER = 9;
    public static final int LENS_STUDIO_DOC_NEW_FIELD_NUMBER = 8;
    public static final int LENS_STUDIO_DOC_OPEN_FIELD_NUMBER = 10;
    public static final int LENS_STUDIO_GIPHY_ADD_FIELD_NUMBER = 14;
    public static final int LENS_STUDIO_MY_LENSES_OPEN_FIELD_NUMBER = 24;
    public static final int LENS_STUDIO_MY_LENSES_SUBMIT_FIELD_NUMBER = 25;
    public static final int LENS_STUDIO_OBJ_ADD_FIELD_NUMBER = 13;
    public static final int LENS_STUDIO_OBJ_IMPORT_FIELD_NUMBER = 12;
    public static final int LENS_STUDIO_PAIRING_DISCONNECT_FIELD_NUMBER = 19;
    public static final int LENS_STUDIO_PAIRING_FAILED_PUSH_FIELD_NUMBER = 21;
    public static final int LENS_STUDIO_PAIRING_PAIR_FIELD_NUMBER = 18;
    public static final int LENS_STUDIO_PAIRING_PUSH_FIELD_NUMBER = 20;
    public static final int LENS_STUDIO_PAIRING_START_FIELD_NUMBER = 17;
    public static final int LENS_STUDIO_PANEL_ATTACH_FIELD_NUMBER = 27;
    public static final int LENS_STUDIO_PANEL_DETACH_FIELD_NUMBER = 26;
    public static final int LENS_STUDIO_PROJECT_INFO_CAMERA_FIELD_NUMBER = 23;
    public static final int LENS_STUDIO_PROJECT_INFO_HINT_FIELD_NUMBER = 22;
    public static final int LENS_STUDIO_RES_ADD_FIELD_NUMBER = 15;
    public static final int LIVE_LOCATION_PUSH_NOTIFICATION_SEND_FIELD_NUMBER = 513;
    public static final int LIVE_LOCATION_UPDATE_RECEIVE_FIELD_NUMBER = 514;
    public static final int LOCATION_SHARING_SETTINGS_UPDATE_FIELD_NUMBER = 2;
    public static final int LOGIN_KIT_AUTH_COMPLETE_FIELD_NUMBER = 38;
    public static final int LOGIN_KIT_AUTH_START_FIELD_NUMBER = 37;
    public static final int LOGIN_WITH_ONETLV1_ATTEMPT_FIELD_NUMBER = 462;
    public static final int LOGIN_WITH_ONETLV3_ATTEMPT_FIELD_NUMBER = 465;
    public static final int LOGIN_WITH_PASSWORD_ATTEMPT_FIELD_NUMBER = 418;
    public static final int MAP_INFERRED_VISIT_FIELD_NUMBER = 595;
    public static final int MAP_ORBIS_STORIES_DATA_FIELD_NUMBER = 273;
    public static final int MAP_STORY_DELETION_FIELD_NUMBER = 573;
    public static final int MAP_STORY_DESTINATION_FIELD_NUMBER = 571;
    public static final int MAP_STORY_METADATA_FIELD_NUMBER = 572;
    public static final int MAP_VERRAZANO_ACTIONMOJI_FIELD_NUMBER = 563;
    public static final int MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER = 156;
    public static final int MERLIN_AUTH_CHECK_EMAIL_PAGE_VIEW_FIELD_NUMBER = 169;
    public static final int MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER = 151;
    public static final int MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER = 168;
    public static final int MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER = 152;
    public static final int MERLIN_AUTH_EMAIL_CODE_SUBMIT_FIELD_NUMBER = 166;
    public static final int MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER = 148;
    public static final int MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER = 160;
    public static final int MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER = 144;
    public static final int MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER = 180;
    public static final int MERLIN_AUTH_EVENT_FIELD_NUMBER = 181;
    public static final int MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER = 153;
    public static final int MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER = 145;
    public static final int MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER = 141;
    public static final int MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER = 162;
    public static final int MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER = 150;
    public static final int MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER = 154;
    public static final int MERLIN_RESPONSE_FIELD_NUMBER = 560;
    public static final int MESSAGE_SUBSCRIPTION_ACTION_FIELD_NUMBER = 475;
    public static final int MINI_ADDRESS_CHANGE_EVENT_FIELD_NUMBER = 318;
    public static final int MINI_ADDRESS_START_EVENT_FIELD_NUMBER = 316;
    public static final int MINI_CLICK_DISTINCT_USER_EVENT_FIELD_NUMBER = 310;
    public static final int MINI_CLICK_EVENT_FIELD_NUMBER = 315;
    public static final int MINI_ERROR_EVENT_FIELD_NUMBER = 317;
    public static final int MINI_FORM_PROGRESS_EVENT_FIELD_NUMBER = 314;
    public static final int MINI_ONBOARDING_COMPLETE_EVENT_FIELD_NUMBER = 311;
    public static final int MINI_ONBOARDING_START_EVENT_FIELD_NUMBER = 308;
    public static final int MINI_PAGEVIEW_EVENT_FIELD_NUMBER = 312;
    public static final int MINI_SCREENSHOT_EVENT_FIELD_NUMBER = 313;
    public static final int MINI_SELECTION_CHANGE_EVENT_FIELD_NUMBER = 309;
    public static final int MIXER_RESPONSE_EVENT_FIELD_NUMBER = 506;
    public static final int MYLENSES_ACTION_FIELD_NUMBER = 610;
    public static final int MYLENSES_COMMUNITY_AUDIENCE_PAGE_VIEW_FIELD_NUMBER = 469;
    public static final int MYLENSES_INSIGHTS_PAGE_VIEW_FIELD_NUMBER = 284;
    public static final int MYLENSES_MANAGEMENT_PAGE_ACTION_FIELD_NUMBER = 264;
    public static final int MYLENSES_MANAGEMENT_PAGE_OPEN_FIELD_NUMBER = 263;
    public static final int MYLENSES_MANAGEMENT_PAGE_VIEW_FIELD_NUMBER = 265;
    public static final int MYLENSES_PAGE_VIEW_FIELD_NUMBER = 609;
    public static final int MYLENSES_RATING_FORM_ACTION_FIELD_NUMBER = 452;
    public static final int OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER = 217;
    public static final int O_AUTH2_EVENT_FIELD_NUMBER = 601;
    private static volatile cs0 PARSER = null;
    public static final int PAYMENTS_KIT_BEGIN_ORDER_ATTEMPT_FIELD_NUMBER = 434;
    public static final int PAYMENTS_KIT_BEGIN_ORDER_COMPLETE_FIELD_NUMBER = 431;
    public static final int PAYMENTS_KIT_CONSUME_ORDER_ATTEMPT_FIELD_NUMBER = 426;
    public static final int PAYMENTS_KIT_CONSUME_ORDER_COMPLETE_FIELD_NUMBER = 427;
    public static final int PAYMENTS_KIT_GET_ITEMS_ATTEMPT_FIELD_NUMBER = 435;
    public static final int PAYMENTS_KIT_GET_ITEMS_COMPLETE_FIELD_NUMBER = 428;
    public static final int PAYMENTS_KIT_GET_UNCONSUMED_ORDERS_ATTEMPT_FIELD_NUMBER = 433;
    public static final int PAYMENTS_KIT_GET_UNCONSUMED_ORDERS_COMPLETE_FIELD_NUMBER = 430;
    public static final int PAYMENTS_KIT_ORDER_ATTEMPT_FIELD_NUMBER = 432;
    public static final int PAYMENTS_KIT_ORDER_COMPLETE_FIELD_NUMBER = 429;
    public static final int PHONE_LOOKUP_STATUS_FIELD_NUMBER = 319;
    public static final int PHONE_MESSAGE_DELIVER_RANKING_METADATA_FIELD_NUMBER = 279;
    public static final int PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER = 132;
    public static final int PHONE_NUMBER_DEFENSE_METADATA_FIELD_NUMBER = 546;
    public static final int PHONE_NUMBER_STORAGE_UPDATE_STATUS_FIELD_NUMBER = 612;
    public static final int PHONE_PARSING_RESULT_FIELD_NUMBER = 412;
    public static final int PHONE_RISK_EVALUATION_FIELD_NUMBER = 581;
    public static final int PHONE_RISK_SIGNAL_FIELD_NUMBER = 582;
    public static final int PHONE_SERVER_RETRY_STATUS_FIELD_NUMBER = 606;
    public static final int PHONE_VERIFY_SERVER_DEBUG_FIELD_NUMBER = 346;
    public static final int PHONE_VERIFY_SERVER_FAILURE_FIELD_NUMBER = 278;
    public static final int PHONE_VERIFY_SERVER_RESULT_FIELD_NUMBER = 293;
    public static final int PHONE_VERIFY_SERVER_SUCCESS_FIELD_NUMBER = 280;
    public static final int PLACE_INTENT_CHAT_SEND_FIELD_NUMBER = 540;
    public static final int PLACE_SEARCH_CALL_SEND_FIELD_NUMBER = 536;
    public static final int PLACE_SEARCH_FALLBACK_RECEIVE_FIELD_NUMBER = 538;
    public static final int PLACE_SEARCH_FALLBACK_SEND_FIELD_NUMBER = 537;
    public static final int PLACE_SEARCH_RESULTS_RECEIVE_FIELD_NUMBER = 539;
    public static final int PLUS_SERVER_UPSELL_EVENT_FIELD_NUMBER = 622;
    public static final int PNVC_SERAPH_DELIVERY_SESSION_MIGRATION_FIELD_NUMBER = 596;
    public static final int PRIVATE_COMPONENT_SERVICE_EVENT_FIELD_NUMBER = 411;
    public static final int PUSH_CAMPAIGN_GLOBAL_TARGETING_EVENT_FIELD_NUMBER = 381;
    public static final int PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER = 59;
    public static final int PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER = 60;
    public static final int PUSH_CAMPAIGN_POST_PUSH_EVENT_FIELD_NUMBER = 343;
    public static final int PUSH_CAMPAIGN_SINGLE_CAMPAIGN_TARGETING_EVENT_FIELD_NUMBER = 342;
    public static final int PUSH_CAMPAIGN_TASK_EVENT_FIELD_NUMBER = 329;
    public static final int PUSH_CAMPAIGN_TRANSIENT_EVENT_FIELD_NUMBER = 334;
    public static final int PUSH_CAMPAIGN_USER_VALIDATION_EVENT_FIELD_NUMBER = 341;
    public static final int PUSH_NOTIFICATION_ACCEPTED_IN_MESH_FIELD_NUMBER = 225;
    public static final int PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER = 46;
    public static final int PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER = 52;
    public static final int PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER = 43;
    public static final int PUSH_NOTIFICATION_FAILURE_IN_MESH_FIELD_NUMBER = 189;
    public static final int PUSH_NOTIFICATION_FAILURE_IN_P_N_S_FIELD_NUMBER = 188;
    public static final int PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER = 53;
    public static final int PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER = 123;
    public static final int PUSH_NOTIFICATION_RECEIVED_IN_MESH_FIELD_NUMBER = 190;
    public static final int PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER = 187;
    public static final int PUSH_NOTIFICATION_STARTED_IN_MESH_FIELD_NUMBER = 227;
    public static final int PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER = 56;
    public static final int PUSH_NOTIFICATION_SUCCESS_IN_MESH_FIELD_NUMBER = 191;
    public static final int PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER = 186;
    public static final int QUESTION_ANSWER_RESPONSE_FIELD_NUMBER = 444;
    public static final int REACTIVATE_ACCOUNT_ATTEMPT_FIELD_NUMBER = 424;
    public static final int RECENTLY_ACTIVE_EVENT_FIELD_NUMBER = 541;
    public static final int REGISTER_WITH_PHONE_EMAIL_ATTEMPT_FIELD_NUMBER = 589;
    public static final int REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER = 480;
    public static final int REGISTRATION_SERVER_CREATE_ACCOUNT_FIELD_NUMBER = 219;
    public static final int REGISTRATION_SERVER_DNU_FIELD_NUMBER = 218;
    public static final int SCAN_SESSION_SERVER_REQUEST_RECEIVE_FIELD_NUMBER = 287;
    public static final int SCAN_SESSION_SERVER_RESPONSE_READY_FIELD_NUMBER = 286;
    public static final int SCAN_SESSION_SERVER_RESPONSE_SEND_FIELD_NUMBER = 285;
    public static final int SEARCH_CANDIDATE_FILTER_FIELD_NUMBER = 616;
    public static final int SEARCH_REQUEST_SERVER_FIELD_NUMBER = 79;
    public static final int SEARCH_RETRIEVAL_FIELD_NUMBER = 524;
    public static final int SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER = 527;
    public static final int SEND_LOGIN_CODE_ATTEMPT_FIELD_NUMBER = 423;
    public static final int SEND_MESSAGE_DECISION_FIELD_NUMBER = 460;
    public static final int SEND_ODLV_CODE_ATTEMPT_FIELD_NUMBER = 461;
    public static final int SEND_TWOFA_CODE_ATTEMPT_FIELD_NUMBER = 466;
    public static final int SERVER_CHAT_CHAT_SEND_FROM_A_I_FIELD_NUMBER = 534;
    public static final int SERVER_DIRECT_SNAP_SEND_FROM_A_I_FIELD_NUMBER = 533;
    public static final int SERVER_FEED_SYNC_FIELD_NUMBER = 440;
    public static final int SERVER_INBOUND_MESSAGE_FIELD_NUMBER = 229;
    public static final int SERVER_KICK_PARTICIPANT_FIELD_NUMBER = 508;
    public static final int SERVER_MESSAGE_SEND_TO_MY_A_I_FIELD_NUMBER = 585;
    public static final int SERVER_OUTBOUND_MESSAGE_FIELD_NUMBER = 228;
    public static final int SERVER_REACTION_EMOJI_SEND_FIELD_NUMBER = 602;
    public static final int SERVER_REQUEST_COF_FIELD_NUMBER = 122;
    public static final int SERVER_WALLPAPER_UPDATE_FIELD_NUMBER = 474;
    public static final int SET_COMMUNICATION_CHANNEL_SERVER_RESULT_FIELD_NUMBER = 599;
    public static final int SHOP_KIT_CAMERA_EXIT_FIELD_NUMBER = 403;
    public static final int SHOP_KIT_PRODUCT_APPLY_FIELD_NUMBER = 402;
    public static final int SHOP_KIT_PRODUCT_IMPRESSION_FIELD_NUMBER = 404;
    public static final int SHOP_KIT_PRODUCT_VIEW_TIME_FIELD_NUMBER = 401;
    public static final int SHOP_KIT_SESSION_CAMERA_BIND_FIELD_NUMBER = 340;
    public static final int SHOP_KIT_SESSION_CREATED_FIELD_NUMBER = 338;
    public static final int SHOP_KIT_SESSION_TERMINATED_FIELD_NUMBER = 339;
    public static final int SIZE_RECOMMENDATION_ERROR_FIELD_NUMBER = 554;
    public static final int SIZE_RECOMMENDATION_PROFILE_FIELD_NUMBER = 553;
    public static final int SIZE_RECOMMENDATION_QUERY_FIELD_NUMBER = 551;
    public static final int SIZE_RECOMMENDATION_RESULT_FIELD_NUMBER = 552;
    public static final int SKATE_EVENT_FIELD_NUMBER = 232;
    public static final int SMS_SUBSCRIPTION_PREFERENCE_CHANGED_EVENT_FIELD_NUMBER = 255;
    public static final int SMS_VENDOR_RANKING_MIGRATION_FIELD_NUMBER = 608;
    public static final int SNAPBOT_A_P_I_CALL_FIELD_NUMBER = 565;
    public static final int SNAPBOT_MEMORY_FIELD_NUMBER = 547;
    public static final int SNAPBOT_REQUEST_FIELD_NUMBER = 519;
    public static final int SNAPBOT_RESPONSE_FIELD_NUMBER = 518;
    public static final int SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER = 63;
    public static final int SNAPCAMERA_LENS_ACTION_FIELD_NUMBER = 62;
    public static final int SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER = 61;
    public static final int SNAPCAMERA_USER_ACTION_FIELD_NUMBER = 64;
    public static final int SNAPCODE_METADATA_FETCH_REQUEST_ERROR_FIELD_NUMBER = 531;
    public static final int SNAPCODE_METADATA_FETCH_REQUEST_RECEIVE_FIELD_NUMBER = 532;
    public static final int SNAPCODE_METADATA_FETCH_REQUEST_SUCCESS_FIELD_NUMBER = 530;
    public static final int SNAP_KIT_DATA_FETCH_EVENT_FIELD_NUMBER = 304;
    public static final int SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER = 170;
    public static final int SNAP_SESSION_SERVER_EVENT_FIELD_NUMBER = 282;
    public static final int SOCIAL_SMS_ACTION_FIELD_NUMBER = 345;
    public static final int SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER = 72;
    public static final int SPECTACLES_FILE_TRANSFER_SERVER_FIELD_NUMBER = 71;
    public static final int SPECTACLES_IDLE_STATE_FIELD_NUMBER = 74;
    public static final int SPECTACLES_OTA_UPDATE_ACTION_SERVER_FIELD_NUMBER = 604;
    public static final int STORY_CREATE_MOB_STORY_FIELD_NUMBER = 101;
    public static final int STORY_DELETE_MOB_STORY_FIELD_NUMBER = 104;
    public static final int STORY_DELETE_STORY_FIELD_NUMBER = 113;
    public static final int STORY_EDIT_MOB_STORY_FIELD_NUMBER = 105;
    public static final int STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER = 120;
    public static final int STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER = 121;
    public static final int STORY_LEAVE_MOB_STORY_FIELD_NUMBER = 110;
    public static final int STORY_STUDIO_LITE_ERROR_FIELD_NUMBER = 590;
    public static final int STORY_STUDIO_LITE_MEDIA_POST_FIELD_NUMBER = 593;
    public static final int STORY_STUDIO_LITE_MEDIA_UPLOAD_FIELD_NUMBER = 591;
    public static final int STORY_STUDIO_LITE_PAGE_ACTION_FIELD_NUMBER = 592;
    public static final int STREAK_SERVER_EVENT_FIELD_NUMBER = 42;
    public static final int SUGGESTED_FRIEND_ACTION_EVENT_FIELD_NUMBER = 479;
    public static final int SUGGESTED_FRIEND_EVENT_FIELD_NUMBER = 78;
    public static final int TALK_STREAMER_RESOLVE_FIELD_NUMBER = 249;
    public static final int TALK_STREAMER_SESSION_FIELD_NUMBER = 250;
    public static final int TIV_ACKNOWLEDGED_SERVER_FIELD_NUMBER = 397;
    public static final int TIV_CREATED_SERVER_FIELD_NUMBER = 575;
    public static final int TIV_NOTIFICATION_DISPLAYED_SERVER_FIELD_NUMBER = 485;
    public static final int TIV_NOTIFICATION_RECEIVED_SERVER_FIELD_NUMBER = 486;
    public static final int TIV_OPENED_SERVER_FIELD_NUMBER = 561;
    public static final int TIV_SENT_FAILURE_SERVER_FIELD_NUMBER = 505;
    public static final int TIV_SENT_SERVER_FIELD_NUMBER = 396;
    public static final int TOKEN_LIFECYCLE_SERVER_EVENT_FIELD_NUMBER = 410;
    public static final int TOKEN_REFRESH_FAILURE_SERVER_FIELD_NUMBER = 568;
    public static final int TRANSCRIBE_AND_CLASSIFY_INFERRED_CLASS_FIELD_NUMBER = 388;
    public static final int TRANSCRIBE_AND_CLASSIFY_SERVER_REQUEST_RECEIVE_FIELD_NUMBER = 390;
    public static final int UPDATE_EMAIL_EVENT_FIELD_NUMBER = 542;
    public static final int USER_DEVICE_SETTINGS_EVENT_FIELD_NUMBER = 625;
    public static final int USER_SESSION_LIFECYCLE_SERVER_EVENT_FIELD_NUMBER = 291;
    public static final int VERIFY_CHANNEL_ATTEMPT_FIELD_NUMBER = 526;
    public static final int VERIFY_COMMUNICATION_CHANNEL_SERVER_CODE_SENT_FIELD_NUMBER = 600;
    public static final int VERIFY_COMMUNICATION_CHANNEL_SERVER_RESULT_FIELD_NUMBER = 598;
    public static final int VERIFY_KIT_EVENT_FIELD_NUMBER = 224;
    public static final int VERIFY_LOGIN_CODE_ATTEMPT_FIELD_NUMBER = 420;
    public static final int VERIFY_ODLV_ATTEMPT_FIELD_NUMBER = 464;
    public static final int VERIFY_TWOFA_ATTEMPT_FIELD_NUMBER = 463;
    public static final int VOICE_NOTES_REQUEST_RECEIVE_FIELD_NUMBER = 391;
    public static final int VOICE_NOTES_RESPONSE_FIELD_NUMBER = 389;
    public static final int WEB_ACTION_FIELD_NUMBER = 382;
    public static final int WEB_FORM_SUBMISSION_OUTCOME_FIELD_NUMBER = 545;
    public static final int WEB_OFF_PLATFORM_SHARE_FIELD_NUMBER = 301;
    public static final int WEB_PAGE_SHARE_FIELD_NUMBER = 303;
    public static final int WEB_PAGE_VIEW_FIELD_NUMBER = 271;
    public static final int WEB_REGISTER_ATTEMPT_FIELD_NUMBER = 559;
    public static final int WEB_REGISTER_REQUEST_CHALLENGE_ATTEMPT_FIELD_NUMBER = 558;
    public static final int WEB_REGISTER_VERIFY_CHALLENGE_ATTEMPT_FIELD_NUMBER = 557;
    public static final int WEB_SERVER_PERFORMANCE_FIELD_NUMBER = 476;
    public static final int WEB_SESSION_FIELD_NUMBER = 386;
    public static final int WEB_SSO_TOKEN_REFRESH_FIELD_NUMBER = 544;
    private int eventTypeCase_ = 0;
    private Object eventType_;

    static {
        n36 n36Var = new n36();
        DEFAULT_INSTANCE = n36Var;
        sm1.j(n36.class, n36Var);
    }

    public static mt5 I() {
        return (mt5) DEFAULT_INSTANCE.n();
    }

    public static void J(n36 n36Var, p5 p5Var) {
        n36Var.getClass();
        n36Var.eventType_ = p5Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_ADJUSTMENT_REMOVED_FIELD_NUMBER;
    }

    public static void K(n36 n36Var, l6 l6Var) {
        n36Var.getClass();
        n36Var.eventType_ = l6Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER;
    }

    public static void L(n36 n36Var, d10 d10Var) {
        n36Var.getClass();
        n36Var.eventType_ = d10Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LENS_ANALYTICS_FIELD_NUMBER;
    }

    public static void M(n36 n36Var, p10 p10Var) {
        n36Var.getClass();
        n36Var.eventType_ = p10Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_SESSION_FIELD_NUMBER;
    }

    public static void N(n36 n36Var, aw0 aw0Var) {
        n36Var.getClass();
        n36Var.eventType_ = aw0Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER;
    }

    public static void O(n36 n36Var, hw0 hw0Var) {
        n36Var.getClass();
        n36Var.eventType_ = hw0Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_SNAP_CREATE_FIELD_NUMBER;
    }

    public static void P(n36 n36Var, c51 c51Var) {
        n36Var.getClass();
        n36Var.eventType_ = c51Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_ASSET_DOWNLOAD_FIELD_NUMBER;
    }

    public static void Q(n36 n36Var, up1 up1Var) {
        n36Var.getClass();
        n36Var.eventType_ = up1Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER;
    }

    public static void R(n36 n36Var, gz1 gz1Var) {
        n36Var.getClass();
        n36Var.eventType_ = gz1Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER;
    }

    public static void S(n36 n36Var, yt2 yt2Var) {
        n36Var.getClass();
        n36Var.eventType_ = yt2Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_EXCEPTION_FIELD_NUMBER;
    }

    public static void T(n36 n36Var, fe3 fe3Var) {
        n36Var.getClass();
        n36Var.eventType_ = fe3Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LENS_SPIN_FIELD_NUMBER;
    }

    public static void U(n36 n36Var, y94 y94Var) {
        n36Var.getClass();
        n36Var.eventType_ = y94Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LENS_SWIPE_FIELD_NUMBER;
    }

    public static void V(n36 n36Var, fv4 fv4Var) {
        n36Var.getClass();
        n36Var.eventType_ = fv4Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_ADJUSTMENT_APPLIED_FIELD_NUMBER;
    }

    public static void W(n36 n36Var, ap5 ap5Var) {
        n36Var.getClass();
        n36Var.eventType_ = ap5Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_ADJUSTMENT_CHANGED_FIELD_NUMBER;
    }

    public static void X(n36 n36Var, vp5 vp5Var) {
        n36Var.getClass();
        n36Var.eventType_ = vp5Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_POSSIBLE_LENS_CRASH_FIELD_NUMBER;
    }

    public static void Y(n36 n36Var, uz5 uz5Var) {
        n36Var.getClass();
        n36Var.eventType_ = uz5Var;
        n36Var.eventTypeCase_ = CAMERA_KIT_LEGAL_PROMPT_FIELD_NUMBER;
    }

    public static n36 q0() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        return this.eventTypeCase_ == 240;
    }

    public final boolean B() {
        return this.eventTypeCase_ == 241;
    }

    public final boolean C() {
        return this.eventTypeCase_ == 234;
    }

    public final boolean D() {
        return this.eventTypeCase_ == 239;
    }

    public final boolean E() {
        return this.eventTypeCase_ == 236;
    }

    public final boolean F() {
        return this.eventTypeCase_ == 238;
    }

    public final boolean G() {
        return this.eventTypeCase_ == 266;
    }

    public final boolean H() {
        return this.eventTypeCase_ == 237;
    }

    public final fv4 a0() {
        return this.eventTypeCase_ == 393 ? (fv4) this.eventType_ : fv4.x();
    }

    public final ap5 b0() {
        return this.eventTypeCase_ == 394 ? (ap5) this.eventType_ : ap5.z();
    }

    public final p5 c0() {
        return this.eventTypeCase_ == 395 ? (p5) this.eventType_ : p5.x();
    }

    public final c51 d0() {
        return this.eventTypeCase_ == 235 ? (c51) this.eventType_ : c51.B();
    }

    public final gz1 e0() {
        return this.eventTypeCase_ == 242 ? (gz1) this.eventType_ : gz1.x();
    }

    public final yt2 f0() {
        return this.eventTypeCase_ == 233 ? (yt2) this.eventType_ : yt2.y();
    }

    public final uz5 g0() {
        return this.eventTypeCase_ == 484 ? (uz5) this.eventType_ : uz5.x();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (pj5.a[lc1Var.ordinal()]) {
            case 1:
                return new n36();
            case 2:
                return new mt5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000Ƚ\u0001\u0000\u0001ɲȽ\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0018<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001c<\u0000\u001d<\u0000\u001e<\u0000\u001f<\u0000 <\u0000!<\u0000\"<\u0000#<\u0000$<\u0000%<\u0000&<\u0000'<\u0000(<\u0000)<\u0000*<\u0000+<\u0000,<\u0000-<\u0000.<\u0000/<\u00000<\u00001<\u00002<\u00003<\u00004<\u00005<\u00006<\u00007<\u00008<\u00009<\u0000:<\u0000;<\u0000<<\u0000=<\u0000><\u0000?<\u0000@<\u0000A<\u0000B<\u0000C<\u0000D<\u0000E<\u0000F<\u0000G<\u0000H<\u0000I<\u0000J<\u0000K<\u0000L<\u0000M<\u0000N<\u0000O<\u0000P<\u0000Q<\u0000R<\u0000S<\u0000T<\u0000e<\u0000h<\u0000i<\u0000n<\u0000q<\u0000t<\u0000u<\u0000v<\u0000w<\u0000x<\u0000y<\u0000z<\u0000{<\u0000|<\u0000}<\u0000~<\u0000\u007f<\u0000\u0080<\u0000\u0081<\u0000\u0083<\u0000\u0084<\u0000\u0085<\u0000\u0086<\u0000\u0087<\u0000\u0088<\u0000\u0089<\u0000\u008a<\u0000\u008b<\u0000\u008c<\u0000\u008d<\u0000\u008e<\u0000\u008f<\u0000\u0090<\u0000\u0091<\u0000\u0092<\u0000\u0093<\u0000\u0094<\u0000\u0095<\u0000\u0096<\u0000\u0097<\u0000\u0098<\u0000\u0099<\u0000\u009a<\u0000\u009b<\u0000\u009c<\u0000\u009d<\u0000\u009e<\u0000\u009f<\u0000 <\u0000¡<\u0000¢<\u0000£<\u0000¤<\u0000¥<\u0000¦<\u0000§<\u0000¨<\u0000©<\u0000ª<\u0000«<\u0000¬<\u0000\u00ad<\u0000®<\u0000¯<\u0000°<\u0000±<\u0000²<\u0000³<\u0000´<\u0000µ<\u0000¶<\u0000·<\u0000¸<\u0000¹<\u0000º<\u0000»<\u0000¼<\u0000½<\u0000¾<\u0000¿<\u0000À<\u0000Á<\u0000Â<\u0000Ã<\u0000Ä<\u0000Å<\u0000Æ<\u0000Ç<\u0000È<\u0000É<\u0000Ê<\u0000Ë<\u0000Ì<\u0000Í<\u0000Î<\u0000Ï<\u0000Ð<\u0000Ñ<\u0000Ò<\u0000Ó<\u0000Ô<\u0000Õ<\u0000Ö<\u0000×<\u0000Ø<\u0000Ù<\u0000Ú<\u0000Û<\u0000Ü<\u0000Ý<\u0000Þ<\u0000ß<\u0000à<\u0000á<\u0000ã<\u0000ä<\u0000å<\u0000æ<\u0000ç<\u0000è<\u0000é<\u0000ê<\u0000ë<\u0000ì<\u0000í<\u0000î<\u0000ï<\u0000ð<\u0000ñ<\u0000ò<\u0000ó<\u0000ô<\u0000õ<\u0000ö<\u0000÷<\u0000ø<\u0000ù<\u0000ú<\u0000û<\u0000ü<\u0000ý<\u0000þ<\u0000ÿ<\u0000Ā<\u0000ā<\u0000Ă<\u0000ă<\u0000Ą<\u0000ą<\u0000Ć<\u0000ć<\u0000Ĉ<\u0000ĉ<\u0000Ċ<\u0000ċ<\u0000Č<\u0000č<\u0000Ď<\u0000ď<\u0000Đ<\u0000đ<\u0000Ē<\u0000ē<\u0000Ĕ<\u0000ĕ<\u0000Ė<\u0000ė<\u0000Ę<\u0000ę<\u0000Ě<\u0000ě<\u0000Ĝ<\u0000ĝ<\u0000Ğ<\u0000ğ<\u0000Ġ<\u0000ġ<\u0000Ģ<\u0000ģ<\u0000Ĥ<\u0000ĥ<\u0000Ħ<\u0000ħ<\u0000Ĭ<\u0000ĭ<\u0000į<\u0000İ<\u0000ı<\u0000Ĳ<\u0000ĳ<\u0000Ĵ<\u0000ĵ<\u0000Ķ<\u0000ķ<\u0000ĸ<\u0000Ĺ<\u0000ĺ<\u0000Ļ<\u0000ļ<\u0000Ľ<\u0000ľ<\u0000Ŀ<\u0000ŀ<\u0000Ł<\u0000ł<\u0000Ń<\u0000ń<\u0000Ņ<\u0000ņ<\u0000Ň<\u0000ň<\u0000ŉ<\u0000Ŏ<\u0000ŏ<\u0000Ő<\u0000ő<\u0000Œ<\u0000œ<\u0000Ŕ<\u0000ŕ<\u0000Ŗ<\u0000ŗ<\u0000Ř<\u0000ř<\u0000Ś<\u0000ś<\u0000Ŝ<\u0000ŝ<\u0000Ş<\u0000ş<\u0000Š<\u0000š<\u0000Ţ<\u0000ţ<\u0000Ť<\u0000ť<\u0000Ŧ<\u0000ŧ<\u0000Ũ<\u0000ũ<\u0000Ū<\u0000ū<\u0000Ŭ<\u0000ŭ<\u0000Ů<\u0000ů<\u0000Ű<\u0000ű<\u0000Ų<\u0000ų<\u0000Ŵ<\u0000ŵ<\u0000Ŷ<\u0000ŷ<\u0000Ÿ<\u0000Ź<\u0000ź<\u0000Ż<\u0000ż<\u0000Ž<\u0000ž<\u0000ſ<\u0000ƀ<\u0000Ɓ<\u0000Ƃ<\u0000ƃ<\u0000Ƅ<\u0000ƅ<\u0000Ɔ<\u0000Ƈ<\u0000ƈ<\u0000Ɖ<\u0000Ɗ<\u0000Ƌ<\u0000ƌ<\u0000ƍ<\u0000Ǝ<\u0000Ə<\u0000Ɛ<\u0000Ƒ<\u0000ƒ<\u0000Ɠ<\u0000Ɣ<\u0000ƕ<\u0000ƚ<\u0000ƛ<\u0000Ɯ<\u0000Ɲ<\u0000ƞ<\u0000Ƣ<\u0000Ƥ<\u0000Ƨ<\u0000ƨ<\u0000Ʃ<\u0000ƪ<\u0000ƫ<\u0000Ƭ<\u0000ƭ<\u0000Ʈ<\u0000Ư<\u0000ư<\u0000Ʊ<\u0000Ʋ<\u0000Ƴ<\u0000ƴ<\u0000Ƶ<\u0000ƶ<\u0000Ʒ<\u0000Ƹ<\u0000ƹ<\u0000ƺ<\u0000ƻ<\u0000Ƽ<\u0000ƽ<\u0000ƾ<\u0000ƿ<\u0000ǀ<\u0000ǁ<\u0000ǂ<\u0000ǃ<\u0000Ǆ<\u0000ǅ<\u0000ǆ<\u0000ǈ<\u0000ǉ<\u0000Ǌ<\u0000ǋ<\u0000ǌ<\u0000Ǎ<\u0000ǎ<\u0000Ǐ<\u0000ǐ<\u0000Ǒ<\u0000ǒ<\u0000Ǔ<\u0000ǔ<\u0000Ǖ<\u0000ǖ<\u0000Ǘ<\u0000ǘ<\u0000Ǚ<\u0000ǚ<\u0000Ǜ<\u0000ǜ<\u0000ǝ<\u0000Ǟ<\u0000ǟ<\u0000Ǡ<\u0000ǡ<\u0000Ǣ<\u0000ǣ<\u0000Ǥ<\u0000ǥ<\u0000Ǧ<\u0000ǧ<\u0000Ǩ<\u0000ǩ<\u0000Ǫ<\u0000ǫ<\u0000ǭ<\u0000Ǯ<\u0000ǯ<\u0000ǰ<\u0000Ǳ<\u0000ǲ<\u0000Ǵ<\u0000ǵ<\u0000Ƕ<\u0000Ƿ<\u0000Ǹ<\u0000ǹ<\u0000Ǻ<\u0000ǻ<\u0000Ǽ<\u0000ǽ<\u0000Ǿ<\u0000ǿ<\u0000Ȁ<\u0000ȁ<\u0000Ȃ<\u0000ȃ<\u0000Ȅ<\u0000ȅ<\u0000Ȇ<\u0000ȇ<\u0000Ȉ<\u0000ȉ<\u0000Ȋ<\u0000ȋ<\u0000Ȍ<\u0000ȍ<\u0000Ȏ<\u0000ȏ<\u0000Ȑ<\u0000ȑ<\u0000Ȓ<\u0000ȓ<\u0000Ȕ<\u0000ȕ<\u0000Ȗ<\u0000ȗ<\u0000Ș<\u0000ș<\u0000Ț<\u0000ț<\u0000Ȝ<\u0000ȝ<\u0000Ȟ<\u0000ȟ<\u0000Ƞ<\u0000ȡ<\u0000Ȣ<\u0000ȣ<\u0000Ȥ<\u0000ȥ<\u0000ȧ<\u0000Ȩ<\u0000ȩ<\u0000Ȫ<\u0000Ȭ<\u0000ȭ<\u0000Ȯ<\u0000ȯ<\u0000Ȱ<\u0000ȱ<\u0000Ȳ<\u0000ȳ<\u0000ȴ<\u0000ȵ<\u0000ȶ<\u0000ȷ<\u0000ȸ<\u0000ȹ<\u0000Ⱥ<\u0000Ȼ<\u0000ȼ<\u0000Ƚ<\u0000Ⱦ<\u0000ȿ<\u0000ɀ<\u0000Ɂ<\u0000ɂ<\u0000Ƀ<\u0000Ʉ<\u0000Ʌ<\u0000Ɇ<\u0000ɇ<\u0000Ɉ<\u0000ɉ<\u0000Ɋ<\u0000ɋ<\u0000Ɍ<\u0000ɍ<\u0000Ɏ<\u0000ɏ<\u0000ɐ<\u0000ɑ<\u0000ɒ<\u0000ɓ<\u0000ɔ<\u0000ɕ<\u0000ɖ<\u0000ɗ<\u0000ɘ<\u0000ə<\u0000ɚ<\u0000ɛ<\u0000ɜ<\u0000ɝ<\u0000ɞ<\u0000ɟ<\u0000ɠ<\u0000ɡ<\u0000ɢ<\u0000ɣ<\u0000ɤ<\u0000ɥ<\u0000ɦ<\u0000ɧ<\u0000ɨ<\u0000ɩ<\u0000ɪ<\u0000ɫ<\u0000ɬ<\u0000ɭ<\u0000ɮ<\u0000ɯ<\u0000ɰ<\u0000ɱ<\u0000ɲ<\u0000", new Object[]{"eventType_", "eventTypeCase_", m91.class, j43.class, qw0.class, i15.class, q56.class, xv5.class, h03.class, zp2.class, fa3.class, wf2.class, y11.class, bs0.class, bi4.class, f66.class, rb1.class, gv3.class, la3.class, qq2.class, ll3.class, o03.class, lw5.class, gm5.class, ix.class, s70.class, ii4.class, h64.class, e52.class, su1.class, be5.class, eu4.class, gx3.class, cn3.class, gk4.class, c84.class, js2.class, wn.class, qd.class, g23.class, l66.class, c3.class, ii0.class, tz.class, as4.class, d25.class, te.class, zl5.class, el3.class, r11.class, tr0.class, ic.class, ep.class, lu0.class, sl5.class, tm.class, l82.class, sa3.class, mx4.class, mk4.class, ju4.class, vb5.class, y15.class, vr4.class, ul5.class, g34.class, p65.class, ma4.class, tm4.class, vz3.class, ws3.class, gm1.class, ac1.class, e45.class, ew1.class, z54.class, a81.class, dc3.class, ax1.class, bu.class, z13.class, c25.class, zr4.class, sn5.class, td1.class, qs4.class, t25.class, pm5.class, f3.class, qc5.class, zu3.class, a64.class, n72.class, l51.class, uw5.class, o66.class, a42.class, e41.class, qx.class, yb1.class, cw1.class, yh0.class, fc1.class, em1.class, vb1.class, kg2.class, yk1.class, hn.class, bd.class, lj0.class, fz.class, r31.class, a82.class, l74.class, rg.class, ed1.class, vh2.class, cg5.class, r6.class, jx1.class, d31.class, ew4.class, it0.class, s10.class, ep3.class, ca4.class, x96.class, ub0.class, x80.class, h43.class, kn1.class, sw3.class, zj4.class, f65.class, xi0.class, er.class, zw3.class, oy.class, ut4.class, jm4.class, s74.class, lz3.class, ke3.class, up2.class, jb3.class, td.class, i35.class, im3.class, gd5.class, ft4.class, en5.class, hw3.class, l13.class, zp5.class, e06.class, xb3.class, pm3.class, qb3.class, tr2.class, us2.class, lo1.class, xj0.class, z90.class, fe1.class, ji2.class, qx5.class, rx1.class, ac5.class, r76.class, nd5.class, e90.class, nt4.class, ln5.class, k76.class, ej0.class, u72.class, w2.class, oh2.class, ld1.class, rn1.class, he.class, ij4.class, q35.class, i4.class, b4.class, sj4.class, hs4.class, ow4.class, d76.class, jx5.class, ga3.class, l55.class, kv4.class, xx1.class, bs2.class, l90.class, ib5.class, vr.class, u4.class, jy1.class, g50.class, y9.class, nr2.class, ah2.class, ob5.class, yt2.class, fe3.class, c51.class, vp5.class, hw0.class, l6.class, y94.class, aw0.class, up1.class, gz1.class, l03.class, ho.class, ae.class, hh2.class, x35.class, ud5.class, ny.class, w80.class, ew5.class, bn.class, vc.class, x56.class, sl1.class, xx5.class, xt0.class, p2.class, oh0.class, mm.class, bx.class, l70.class, ac4.class, u14.class, ho4.class, p10.class, s30.class, s13.class, qt0.class, k31.class, lb4.class, xy.class, w31.class, zn.class, oo.class, p0.class, ec0.class, ps4.class, q62.class, pc5.class, g.class, aa3.class, e74.class, ar3.class, f.class, dc6.class, j26.class, p06.class, b7.class, jg2.class, uw0.class, d93.class, s25.class, ue2.class, u3.class, vm3.class, oq3.class, i14.class, qf2.class, uc0.class, c20.class, xl4.class, ix4.class, gr5.class, qf3.class, nn4.class, j75.class, ih5.class, cb4.class, fq3.class, j53.class, y04.class, nv2.class, lw1.class, ah.class, jj5.class, bj.class, zn1.class, pz2.class, n93.class, hl5.class, ot.class, x8.class, fo5.class, ky5.class, bx2.class, vm2.class, fa6.class, l83.class, mj3.class, sy2.class, e86.class, he5.class, j45.class, a32.class, gl3.class, ri4.class, ye1.class, y41.class, ev0.class, gi.class, vb2.class, ur1.class, gd0.class, wn4.class, d8.class, pr5.class, ol2.class, r16.class, mb4.class, yv2.class, j14.class, pn0.class, u75.class, rx4.class, i30.class, nh1.class, n12.class, r71.class, or1.class, kb6.class, hh1.class, vx0.class, bg3.class, ob2.class, v12.class, ts.class, rh5.class, pq3.class, t53.class, bc.class, h84.class, s53.class, sv2.class, ai4.class, pr.class, or5.class, iz2.class, ky3.class, eb4.class, c94.class, a14.class, j63.class, fv4.class, ap5.class, p5.class, ue.class, k45.class, no3.class, kf5.class, f96.class, ko2.class, o42.class, cu1.class, ee2.class, kt3.class, m82.class, xw3.class, ta3.class, i54.class, hu3.class, ui0.class, n20.class, ij5.class, hf.class, wc2.class, k62.class, eg2.class, p03.class, i64.class, ml3.class, dw1.class, hv3.class, ma3.class, fm1.class, rq2.class, tv2.class, ib2.class, kl2.class, p53.class, h0.class, fd2.class, dt.class, ri.class, af.class, z2.class, yh3.class, ld4.class, kp4.class, bl0.class, nq.class, dn2.class, f85.class, qt3.class, nw2.class, wa0.class, k25.class, wq2.class, u03.class, ft5.class, g36.class, ly.class, sm0.class, kc0.class, u80.class, a0.class, jm5.class, kc5.class, lg3.class, f56.class, bf2.class, jv5.class, hp2.class, pd2.class, y6.class, qh5.class, k43.class, da2.class, cn1.class, ol4.class, mm1.class, kw1.class, zo.class, uz5.class, go5.class, ly5.class, fl.class, ua.class, fq0.class, m83.class, h46.class, hk1.class, nj3.class, l05.class, p42.class, c1.class, iu5.class, lk5.class, du1.class, ka5.class, lq4.class, mg4.class, v4.class, ab6.class, l44.class, ck.class, f21.class, a80.class, is0.class, gh0.class, tm1.class, rw1.class, k44.class, ty2.class, b15.class, wh4.class, v54.class, d01.class, ba1.class, it3.class, fe2.class, s40.class, ih4.class, v06.class, i95.class, en.class, ow5.class, k2.class, zv5.class, s56.class, ri3.class, o73.class, lk3.class, wc5.class, ax5.class, vm5.class, u66.class, z25.class, pf.class, ku2.class, p50.class, hg3.class, ag3.class, xq2.class, uu3.class, xl1.class, l71.class, or4.class, p15.class, ph4.class, o54.class, pq.class, t75.class, qx4.class, vn4.class, tl0.class, f86.class, g62.class, kc3.class, qw1.class, zk3.class, lo2.class, sf0.class, ki2.class, mf5.class, s01.class, e82.class, bi2.class, by1.class, j34.class, ie5.class, nl.class, k60.class, cw.class, zt4.class, xd5.class, tl3.class, qv3.class, hg0.class, ga.class, su.class, cr4.class, gb6.class, z7.class, i94.class, ed.class, yx.class, j80.class, kn.class, nw1.class, du0.class, s3.class, ra1.class, h7.class, kf0.class, la6.class, he0.class, df0.class, kk.class, l62.class, yl5.class, o64.class, zb5.class, ov1.class, gy4.class, e63.class, p62.class, v03.class, ch1.class, gr1.class, i2.class, oj.class, vv1.class, j62.class, dg2.class, c62.class, hc5.class, b76.class, ia6.class, gs3.class, jm0.class, d10.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (n36.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final d10 h0() {
        return this.eventTypeCase_ == 626 ? (d10) this.eventType_ : d10.D();
    }

    public final aw0 i0() {
        return this.eventTypeCase_ == 240 ? (aw0) this.eventType_ : aw0.w();
    }

    public final up1 j0() {
        return this.eventTypeCase_ == 241 ? (up1) this.eventType_ : up1.A();
    }

    public final fe3 k0() {
        return this.eventTypeCase_ == 234 ? (fe3) this.eventType_ : fe3.y();
    }

    public final y94 l0() {
        return this.eventTypeCase_ == 239 ? (y94) this.eventType_ : y94.H();
    }

    public final vp5 m0() {
        return this.eventTypeCase_ == 236 ? (vp5) this.eventType_ : vp5.x();
    }

    public final l6 n0() {
        return this.eventTypeCase_ == 238 ? (l6) this.eventType_ : l6.N();
    }

    public final p10 o0() {
        return this.eventTypeCase_ == 266 ? (p10) this.eventType_ : p10.C();
    }

    public final hw0 p0() {
        return this.eventTypeCase_ == 237 ? (hw0) this.eventType_ : hw0.A();
    }

    public final boolean s() {
        return this.eventTypeCase_ == 393;
    }

    public final boolean t() {
        return this.eventTypeCase_ == 394;
    }

    public final boolean u() {
        return this.eventTypeCase_ == 395;
    }

    public final boolean v() {
        return this.eventTypeCase_ == 235;
    }

    public final boolean w() {
        return this.eventTypeCase_ == 242;
    }

    public final boolean x() {
        return this.eventTypeCase_ == 233;
    }

    public final boolean y() {
        return this.eventTypeCase_ == 484;
    }

    public final boolean z() {
        return this.eventTypeCase_ == 626;
    }
}
