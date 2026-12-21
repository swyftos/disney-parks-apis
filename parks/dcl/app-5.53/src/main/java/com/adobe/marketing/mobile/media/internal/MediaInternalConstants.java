package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class MediaInternalConstants {
    static final String EXTENSION_LOG_TAG = "Media";
    static final String FRIENDLY_NAME = "Media";
    static final String STATE_OWNER = "stateowner";

    private MediaInternalConstants() {
    }

    static final class Media {
        static final String EVENT_NAME_SESSION_CREATED = "com.adobe.eventsource.media.sessioncreated";
        static final String EVENT_SOURCE_TRACKER_REQUEST = "com.adobe.eventsource.media.requesttracker";
        static final String EVENT_SOURCE_TRACK_MEDIA = "com.adobe.eventsource.media.trackmedia";
        static final String SHARED_STATE_NAME = "com.adobe.module.media";

        private Media() {
        }
    }

    static final class Networking {
        static final String HEADER_KEY_AEP_VALIDATION_TOKEN = "X-Adobe-AEP-Validation-Token";
        static final String HTTP_HEADER_CONTENT_TYPE_JSON_APPLICATION = "application/json";
        static final String HTTP_HEADER_KEY_CONTENT_TYPE = "Content-Type";

        private Networking() {
        }
    }

    static final class Configuration {
        static final String ANALYTICS_RSID = "analytics.rsids";
        static final String ANALYTICS_TRACKING_SERVER = "analytics.server";
        static final String EXPERIENCE_CLOUD_ORGID = "experienceCloud.org";
        static final String GLOBAL_PRIVACY = "global.privacy";
        static final String MEDIA_APP_VERSION = "media.appVersion";
        static final String MEDIA_CHANNEL = "media.channel";
        static final String MEDIA_COLLECTION_SERVER = "media.collectionServer";
        static final String MEDIA_DEBUG_LOGGING = "media.debugLogging";
        static final String MEDIA_OVP = "media.ovp";
        static final String MEDIA_PLAYER_NAME = "media.playerName";
        static final String MEDIA_TRACKING_SERVER = "media.trackingServer";
        static final String SHARED_STATE_NAME = "com.adobe.module.configuration";

        private Configuration() {
        }
    }

    static final class Identity {
        static final String BLOB = "blob";
        static final String LOC_HINT = "locationhint";
        static final String MARKETING_VISITOR_ID = "mid";
        static final String SHARED_STATE_NAME = "com.adobe.module.identity";
        static final String VISITOR_IDS_LIST = "visitoridslist";
        static final String VISITOR_ID_KEYS_ID = "ID";
        static final String VISITOR_ID_KEYS_ID_ORIGIN = "ID_ORIGIN";
        static final String VISITOR_ID_KEYS_ID_TYPE = "ID_TYPE";
        static final String VISITOR_ID_KEYS_STATE = "STATE";

        private Identity() {
        }
    }

    static final class Analytics {
        static final String ANALYTICS_VISITOR_ID = "aid";
        static final String SHARED_STATE_NAME = "com.adobe.module.analytics";
        static final String VISITOR_ID = "vid";

        private Analytics() {
        }
    }

    static final class Assurance {
        static final String INTEGRATION_ID = "integrationid";
        static final String SHARED_STATE_NAME = "com.adobe.assurance";

        private Assurance() {
        }
    }

    static final class EventDataKeys {
        private EventDataKeys() {
        }

        static final class Config {
            static final String CHANNEL = "config.channel";
            static final String DOWNLOADED_CONTENT = "config.downloadedcontent";

            private Config() {
            }
        }

        static final class MediaInfo {
            static final String GRANULAR_AD_TRACKING = "media.granularadtracking";
            static final String ID = "media.id";
            static final String LENGTH = "media.length";
            static final String MEDIA_TYPE = "media.type";
            static final String NAME = "media.name";
            static final String PREROLL_TRACKING_WAITING_TIME = "media.prerollwaitingtime";
            static final String RESUMED = "media.resumed";
            static final String STREAM_TYPE = "media.streamtype";

            private MediaInfo() {
            }
        }

        static final class AdBreakInfo {
            static final String NAME = "adbreak.name";
            static final String POSITION = "adbreak.position";
            static final String START_TIME = "adbreak.starttime";

            private AdBreakInfo() {
            }
        }

        static final class AdInfo {
            static final String ID = "ad.id";
            static final String LENGTH = "ad.length";
            static final String NAME = "ad.name";
            static final String POSITION = "ad.position";

            private AdInfo() {
            }
        }

        static final class ChapterInfo {
            static final String LENGTH = "chapter.length";
            static final String NAME = "chapter.name";
            static final String POSITION = "chapter.position";
            static final String START_TIME = "chapter.starttime";

            private ChapterInfo() {
            }
        }

        static final class QoEInfo {
            static final String BITRATE = "qoe.bitrate";
            static final String DROPPED_FRAMES = "qoe.droppedframes";
            static final String FPS = "qoe.fps";
            static final String STARTUP_TIME = "qoe.startuptime";

            private QoEInfo() {
            }
        }

        static final class ErrorInfo {
            static final String ID = "error.id";
            static final String SOURCE = "error.source";

            private ErrorInfo() {
            }
        }

        static final class StateInfo {
            static final int STATE_LIMIT = 10;
            static final String STATE_NAME_KEY = "state.name";

            private StateInfo() {
            }
        }

        static final class Tracker {
            static final String BACKEND_SESSION_ID = "mediaservice.sessionid";
            static final String EVENT_INTERNAL = "event.internal";
            static final String EVENT_METADATA = "event.metadata";
            static final String EVENT_NAME = "event.name";
            static final String EVENT_PARAM = "event.param";
            static final String EVENT_TIMESTAMP = "event.timestamp";
            static final String ID = "trackerid";
            static final String PLAYHEAD = "time.playhead";
            static final String SESSION_ID = "sessionid";

            private Tracker() {
            }
        }

        static final class MediaEventName {
            static final String ADBREAK_COMPLETE = "adbreakcomplete";
            static final String ADBREAK_START = "adbreakstart";
            static final String AD_COMPLETE = "adcomplete";
            static final String AD_SKIP = "adskip";
            static final String AD_START = "adstart";
            static final String BITRATE_CHANGE = "bitratechange";
            static final String BUFFER_COMPLETE = "buffercomplete";
            static final String BUFFER_START = "bufferstart";
            static final String CHAPTER_COMPLETE = "chaptercomplete";
            static final String CHAPTER_SKIP = "chapterskip";
            static final String CHAPTER_START = "chapterstart";
            static final String COMPLETE = "complete";
            static final String ERROR = "error";
            static final String PAUSE = "pause";
            static final String PLAY = "play";
            static final String PLAYHEAD_UPDATE = "playheadupdate";
            static final String QOE_UPDATE = "qoeupdate";
            static final String SEEK_COMPLETE = "seekcomplete";
            static final String SEEK_START = "seekstart";
            static final String SESSION_END = "sessionend";
            static final String SESSION_START = "sessionstart";
            static final String STATE_END = "stateend";
            static final String STATE_START = "statestart";

            private MediaEventName() {
            }
        }

        static final class StandardMediaMetadata {
            static final String AD_LOAD = "a.media.adLoad";
            static final String ALBUM = "a.media.album";
            static final String ARTIST = "a.media.artist";
            static final String ASSET_ID = "a.media.asset";
            static final String AUTH = "a.media.pass.auth";
            static final String AUTHOR = "a.media.author";
            static final String DAY_PART = "a.media.dayPart";
            static final String EPISODE = "a.media.episode";
            static final String FEED = "a.media.feed";
            static final String FIRST_AIR_DATE = "a.media.airDate";
            static final String FIRST_DIGITAL_DATE = "a.media.digitalDate";
            static final String GENRE = "a.media.genre";
            static final String LABEL = "a.media.label";
            static final String MVPD = "a.media.pass.mvpd";
            static final String NETWORK = "a.media.network";
            static final String ORIGINATOR = "a.media.originator";
            static final String PUBLISHER = "a.media.publisher";
            static final String RATING = "a.media.rating";
            static final String SEASON = "a.media.season";
            static final String SHOW = "a.media.show";
            static final String SHOW_TYPE = "a.media.type";
            static final String STATION = "a.media.station";
            static final String STREAM_FORMAT = "a.media.format";

            private StandardMediaMetadata() {
            }
        }

        static final class StandardAdMetadata {
            static final String ADVERTISER = "a.media.ad.advertiser";
            static final String CAMPAIGN_ID = "a.media.ad.campaign";
            static final String CREATIVE_ID = "a.media.ad.creative";
            static final String CREATIVE_URL = "a.media.ad.creativeURL";
            static final String PLACEMENT_ID = "a.media.ad.placement";
            static final String SITE_ID = "a.media.ad.site";

            private StandardAdMetadata() {
            }
        }
    }
}
