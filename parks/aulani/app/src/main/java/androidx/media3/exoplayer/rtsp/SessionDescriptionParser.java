package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
final class SessionDescriptionParser {
    private static final String ATTRIBUTE_TYPE = "a";
    private static final String BANDWIDTH_TYPE = "b";
    private static final String CONNECTION_TYPE = "c";
    private static final String EMAIL_TYPE = "e";
    private static final String INFORMATION_TYPE = "i";
    private static final String KEY_TYPE = "k";
    private static final String MEDIA_TYPE = "m";
    private static final String ORIGIN_TYPE = "o";
    private static final String PHONE_NUMBER_TYPE = "p";
    private static final String REPEAT_TYPE = "r";
    private static final String SESSION_TYPE = "s";
    private static final String TAG = "SDPParser";
    private static final String TIMING_TYPE = "t";
    private static final String URI_TYPE = "u";
    private static final String VERSION_TYPE = "v";
    private static final String ZONE_TYPE = "z";
    private static final Pattern SDP_LINE_PATTERN = Pattern.compile("([a-z])=\\s?((?:.|\f)++)");
    private static final Pattern SDP_LINE_WITH_EMPTY_VALUE_PATTERN = Pattern.compile("^([a-z])=$");
    private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\f)*+))?");
    private static final Pattern MEDIA_DESCRIPTION_PATTERN = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    public static SessionDescription parse(String str) throws ParserException {
        String str2;
        SessionDescription.Builder builder = new SessionDescription.Builder();
        MediaDescription.Builder mediaDescriptionLine = null;
        boolean z = false;
        for (String str3 : RtspMessageUtil.splitRtspMessageBody(str)) {
            String strTrim = str3.trim();
            if (!strTrim.isEmpty()) {
                Matcher matcher = SDP_LINE_PATTERN.matcher(strTrim);
                if (matcher.matches()) {
                    String str4 = (String) Preconditions.checkNotNull(matcher.group(1));
                    String str5 = (String) Preconditions.checkNotNull(matcher.group(2));
                    switch (str4.hashCode()) {
                        case 97:
                            if (!str4.equals("a")) {
                                continue;
                            } else if (!z) {
                                Matcher matcher2 = ATTRIBUTE_PATTERN.matcher(str5);
                                if (!matcher2.matches()) {
                                    throw ParserException.createForMalformedManifest("Malformed Attribute line: " + strTrim, null);
                                }
                                String str6 = (String) Preconditions.checkNotNull(matcher2.group(1));
                                String strNullToEmpty = Strings.nullToEmpty(matcher2.group(2));
                                if (mediaDescriptionLine == null) {
                                    builder.addAttribute(str6, strNullToEmpty);
                                } else {
                                    mediaDescriptionLine.addAttribute(str6, strNullToEmpty);
                                }
                            } else {
                                continue;
                            }
                            break;
                        case 98:
                            if (!str4.equals(BANDWIDTH_TYPE)) {
                                continue;
                            } else if (!z) {
                                String[] strArrSplit = Util.split(str5, ":\\s?");
                                Preconditions.checkArgument(strArrSplit.length == 2);
                                int i = Integer.parseInt(strArrSplit[1]);
                                if (mediaDescriptionLine == null) {
                                    builder.setBitrate(i * 1000);
                                } else {
                                    mediaDescriptionLine.setBitrate(i * 1000);
                                }
                            }
                            break;
                        case 99:
                            if (!str4.equals(CONNECTION_TYPE)) {
                                continue;
                            } else if (!z) {
                                if (mediaDescriptionLine == null) {
                                    builder.setConnection(str5);
                                } else {
                                    mediaDescriptionLine.setConnection(str5);
                                }
                            }
                            break;
                        case ComposeSessionReplayConstants.Defaults.DEFAULT_PLACEHOLDER_SIZE /* 100 */:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            continue;
                        case 101:
                            if (str4.equals(EMAIL_TYPE)) {
                                builder.setEmailAddress(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 105:
                            if (!str4.equals("i")) {
                                continue;
                            } else if (!z) {
                                if (mediaDescriptionLine == null) {
                                    builder.setSessionInfo(str5);
                                } else {
                                    mediaDescriptionLine.setMediaTitle(str5);
                                }
                            }
                            break;
                        case 107:
                            if (!str4.equals(KEY_TYPE)) {
                                continue;
                            } else if (!z) {
                                if (mediaDescriptionLine == null) {
                                    builder.setKey(str5);
                                } else {
                                    mediaDescriptionLine.setKey(str5);
                                }
                            }
                            break;
                        case 109:
                            if (str4.equals("m")) {
                                if (mediaDescriptionLine != null) {
                                    addMediaDescriptionToSession(builder, mediaDescriptionLine);
                                }
                                mediaDescriptionLine = parseMediaDescriptionLine(str5);
                                z = mediaDescriptionLine == null;
                            } else {
                                continue;
                            }
                            break;
                        case 111:
                            if (str4.equals(ORIGIN_TYPE)) {
                                builder.setOrigin(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 112:
                            if (str4.equals("p")) {
                                builder.setPhoneNumber(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 114:
                            str2 = REPEAT_TYPE;
                            break;
                        case 115:
                            if (str4.equals("s")) {
                                builder.setSessionName(str5);
                            } else {
                                continue;
                            }
                            break;
                        case AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID /* 116 */:
                            if (str4.equals(TIMING_TYPE)) {
                                builder.setTiming(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 117:
                            if (str4.equals(URI_TYPE)) {
                                builder.setUri(Uri.parse(str5));
                            } else {
                                continue;
                            }
                            break;
                        case 118:
                            if (str4.equals("v")) {
                                if (!SessionDescription.SUPPORTED_SDP_VERSION.equals(str5)) {
                                    throw ParserException.createForMalformedManifest(String.format("SDP version %s is not supported.", str5), null);
                                }
                            } else {
                                continue;
                            }
                            break;
                        case 122:
                            str2 = ZONE_TYPE;
                            break;
                    }
                    str4.equals(str2);
                } else {
                    Matcher matcher3 = SDP_LINE_WITH_EMPTY_VALUE_PATTERN.matcher(strTrim);
                    if (!matcher3.matches() || !Objects.equals(matcher3.group(1), "i")) {
                        throw ParserException.createForMalformedManifest("Malformed SDP line: " + strTrim, null);
                    }
                }
            }
        }
        if (mediaDescriptionLine != null) {
            addMediaDescriptionToSession(builder, mediaDescriptionLine);
        }
        try {
            return builder.build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    private static void addMediaDescriptionToSession(SessionDescription.Builder builder, MediaDescription.Builder builder2) throws ParserException {
        try {
            builder.addMediaDescription(builder2.build());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    private static MediaDescription.Builder parseMediaDescriptionLine(String str) throws ParserException {
        Matcher matcher = MEDIA_DESCRIPTION_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.createForMalformedManifest("Malformed SDP media description line: " + str, null);
        }
        try {
            return new MediaDescription.Builder((String) Preconditions.checkNotNull(matcher.group(1)), Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(2))), (String) Preconditions.checkNotNull(matcher.group(3)), Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(4))));
        } catch (NumberFormatException e) {
            Log.w(TAG, "Malformed SDP media description line: " + str, e);
            return null;
        }
    }

    private SessionDescriptionParser() {
    }
}
