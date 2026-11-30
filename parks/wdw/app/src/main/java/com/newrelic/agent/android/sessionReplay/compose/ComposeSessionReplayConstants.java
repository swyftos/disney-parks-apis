package com.newrelic.agent.android.sessionReplay.compose;

import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\f\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants;", "", "()V", "CSS", "CacheKeys", "Defaults", "Formats", "HtmlElements", "LogTags", "Masking", "Modes", "PainterClassNames", "PrivacyTags", "ReflectionFields", "SemanticsKeys", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ComposeSessionReplayConstants {
    public static final int $stable = 0;

    @NotNull
    public static final ComposeSessionReplayConstants INSTANCE = new ComposeSessionReplayConstants();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b2\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$CSS;", "", "()V", "AUTO", "", "AUTO_WIDTH_FULL_HEIGHT", "BACKGROUND_COLOR", "BACKGROUND_IMAGE", "BACKGROUND_POSITION", "BACKGROUND_REPEAT", "BACKGROUND_SIZE", "BOLD", "BREAK_WORD", "CENTER", "COLOR", "CONTAIN", "COVER", "CURSIVE", "FONT_FAMILY", "FONT_FAMILY_CURSIVE", "FONT_FAMILY_DEFAULT", "FONT_FAMILY_MONOSPACE", "FONT_FAMILY_SANS_SERIF", "FONT_FAMILY_SERIF", "FONT_SIZE", "FONT_STYLE", "FONT_WEIGHT", "FULL_SIZE", "FULL_WIDTH_AUTO_HEIGHT", "HEIGHT", "ITALIC", "LEFT", "LEFT_ALIGN", "LINE_HEIGHT", "MONOSPACE", "NORMAL", "NO_REPEAT", "PLACEHOLDER", "PRE_WRAP", "PX_UNIT", "RIGHT", "SANS_SERIF", "SERIF", "STYLE", "TEXT_ALIGN", "TOP", "WEIGHT_BLACK", "WEIGHT_EXTRA_BOLD", "WEIGHT_LIGHT", "WEIGHT_MEDIUM", "WEIGHT_SEMI_BOLD", "WHITE_SPACE", "WIDTH", "WORD_WRAP", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class CSS {
        public static final int $stable = 0;

        @NotNull
        public static final String AUTO = "auto";

        @NotNull
        public static final String AUTO_WIDTH_FULL_HEIGHT = "auto 100%";

        @NotNull
        public static final String BACKGROUND_COLOR = "background-color";

        @NotNull
        public static final String BACKGROUND_IMAGE = "background-image";

        @NotNull
        public static final String BACKGROUND_POSITION = "background-position";

        @NotNull
        public static final String BACKGROUND_REPEAT = "background-repeat";

        @NotNull
        public static final String BACKGROUND_SIZE = "background-size";

        @NotNull
        public static final String BOLD = "bold";

        @NotNull
        public static final String BREAK_WORD = "break-word";

        @NotNull
        public static final String CENTER = "center";

        @NotNull
        public static final String COLOR = "color";

        @NotNull
        public static final String CONTAIN = "contain";

        @NotNull
        public static final String COVER = "cover";

        @NotNull
        public static final String CURSIVE = "cursive";

        @NotNull
        public static final String FONT_FAMILY = "font-family";

        @NotNull
        public static final String FONT_FAMILY_CURSIVE = "font-family: cursive; font-weight: normal; font-style: normal;";

        @NotNull
        public static final String FONT_FAMILY_DEFAULT = "font-family: sans-serif; font-weight: normal; font-style: normal;";

        @NotNull
        public static final String FONT_FAMILY_MONOSPACE = "font-family: monospace; font-weight: normal; font-style: normal;";

        @NotNull
        public static final String FONT_FAMILY_SANS_SERIF = "font-family: sans-serif; font-weight: normal; font-style: normal;";

        @NotNull
        public static final String FONT_FAMILY_SERIF = "font-family: serif; font-weight: normal; font-style: normal;";

        @NotNull
        public static final String FONT_SIZE = "font-size";

        @NotNull
        public static final String FONT_STYLE = "font-style";

        @NotNull
        public static final String FONT_WEIGHT = "font-weight";

        @NotNull
        public static final String FULL_SIZE = "100% 100%";

        @NotNull
        public static final String FULL_WIDTH_AUTO_HEIGHT = "100% auto";

        @NotNull
        public static final String HEIGHT = "height";

        @NotNull
        public static final CSS INSTANCE = new CSS();

        @NotNull
        public static final String ITALIC = "italic";

        @NotNull
        public static final String LEFT = "left";

        @NotNull
        public static final String LEFT_ALIGN = "left";

        @NotNull
        public static final String LINE_HEIGHT = "line-height";

        @NotNull
        public static final String MONOSPACE = "monospace";

        @NotNull
        public static final String NORMAL = "normal";

        @NotNull
        public static final String NO_REPEAT = "no-repeat";

        @NotNull
        public static final String PLACEHOLDER = "placeholder";

        @NotNull
        public static final String PRE_WRAP = "pre-wrap";

        @NotNull
        public static final String PX_UNIT = "px";

        @NotNull
        public static final String RIGHT = "right";

        @NotNull
        public static final String SANS_SERIF = "sans-serif";

        @NotNull
        public static final String SERIF = "serif";

        @NotNull
        public static final String STYLE = "style";

        @NotNull
        public static final String TEXT_ALIGN = "text-align";

        @NotNull
        public static final String TOP = "top";

        @NotNull
        public static final String WEIGHT_BLACK = "900";

        @NotNull
        public static final String WEIGHT_EXTRA_BOLD = "800";

        @NotNull
        public static final String WEIGHT_LIGHT = "300";

        @NotNull
        public static final String WEIGHT_MEDIUM = "500";

        @NotNull
        public static final String WEIGHT_SEMI_BOLD = "600";

        @NotNull
        public static final String WHITE_SPACE = "white-space";

        @NotNull
        public static final String WIDTH = "width";

        @NotNull
        public static final String WORD_WRAP = "word-wrap";

        private CSS() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$CacheKeys;", "", "()V", "DIMENSION_SEPARATOR", "", "SEPARATOR", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class CacheKeys {
        public static final int $stable = 0;

        @NotNull
        public static final String DIMENSION_SEPARATOR = "x";

        @NotNull
        public static final CacheKeys INSTANCE = new CacheKeys();

        @NotNull
        public static final String SEPARATOR = "_";

        private CacheKeys() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$Defaults;", "", "()V", "DEFAULT_BACKGROUND_COLOR", "", "DEFAULT_FONT_NAME", "DEFAULT_FONT_SIZE", "", "DEFAULT_ICON_SIZE", "", "DEFAULT_PLACEHOLDER_SIZE", "DEFAULT_TEXT_COLOR", "EM_TO_PX_MULTIPLIER", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Defaults {
        public static final int $stable = 0;

        @NotNull
        public static final String DEFAULT_BACKGROUND_COLOR = "FFFFFF";

        @NotNull
        public static final String DEFAULT_FONT_NAME = "default";
        public static final float DEFAULT_FONT_SIZE = 14.0f;
        public static final int DEFAULT_ICON_SIZE = 24;
        public static final int DEFAULT_PLACEHOLDER_SIZE = 100;

        @NotNull
        public static final String DEFAULT_TEXT_COLOR = "000000";
        public static final float EM_TO_PX_MULTIPLIER = 16.0f;

        @NotNull
        public static final Defaults INSTANCE = new Defaults();

        private Defaults() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$Formats;", "", "()V", "COLON_SPACE", "", "COLOR_HEX_PREFIX", "FLOAT_TWO_DECIMAL", "FLOAT_TWO_DECIMAL_PX", "SEMICOLON_SPACE", "URL_FORMAT", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Formats {
        public static final int $stable = 0;

        @NotNull
        public static final String COLON_SPACE = ": ";

        @NotNull
        public static final String COLOR_HEX_PREFIX = "#";

        @NotNull
        public static final String FLOAT_TWO_DECIMAL = "%.2f";

        @NotNull
        public static final String FLOAT_TWO_DECIMAL_PX = "%.2fpx";

        @NotNull
        public static final Formats INSTANCE = new Formats();

        @NotNull
        public static final String SEMICOLON_SPACE = "; ";

        @NotNull
        public static final String URL_FORMAT = "url(%s)";

        private Formats() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$HtmlElements;", "", "()V", "INPUT_TYPE_TEXT", "", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class HtmlElements {
        public static final int $stable = 0;

        @NotNull
        public static final String INPUT_TYPE_TEXT = "text";

        @NotNull
        public static final HtmlElements INSTANCE = new HtmlElements();

        private HtmlElements() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$LogTags;", "", "()V", "COMPOSE_IMAGE", "", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class LogTags {
        public static final int $stable = 0;

        @NotNull
        public static final String COMPOSE_IMAGE = "ComposeImageThingy";

        @NotNull
        public static final LogTags INSTANCE = new LogTags();

        private LogTags() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$Masking;", "", "()V", "MASK_CHARACTER", "", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Masking {
        public static final int $stable = 0;

        @NotNull
        public static final Masking INSTANCE = new Masking();

        @NotNull
        public static final String MASK_CHARACTER = "*";

        private Masking() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$Modes;", "", "()V", "CUSTOM", "", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Modes {
        public static final int $stable = 0;

        @NotNull
        public static final String CUSTOM = "custom";

        @NotNull
        public static final Modes INSTANCE = new Modes();

        private Modes() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$PainterClassNames;", "", "()V", "ASYNC_IMAGE_PAINTER", "", "FOUNDATION_IMAGE", "PAINTER", "PAINTER_MODIFIER", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class PainterClassNames {
        public static final int $stable = 0;

        @NotNull
        public static final String ASYNC_IMAGE_PAINTER = "AsyncImagePainter";

        @NotNull
        public static final String FOUNDATION_IMAGE = "foundation.Image";

        @NotNull
        public static final PainterClassNames INSTANCE = new PainterClassNames();

        @NotNull
        public static final String PAINTER = "Painter";

        @NotNull
        public static final String PAINTER_MODIFIER = "PainterModifier";

        private PainterClassNames() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$PrivacyTags;", "", "()V", "MASK", "", "UNMASK", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class PrivacyTags {
        public static final int $stable = 0;

        @NotNull
        public static final PrivacyTags INSTANCE = new PrivacyTags();

        @NotNull
        public static final String MASK = "nr-mask";

        @NotNull
        public static final String UNMASK = "nr-unmask";

        private PrivacyTags() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$ReflectionFields;", "", "()V", "BACKGROUND_ELEMENT_CLASS", "", "COLOR_FIELD", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class ReflectionFields {
        public static final int $stable = 0;

        @NotNull
        public static final String BACKGROUND_ELEMENT_CLASS = "androidx.compose.foundation.BackgroundElement";

        @NotNull
        public static final String COLOR_FIELD = "color";

        @NotNull
        public static final ReflectionFields INSTANCE = new ReflectionFields();

        private ReflectionFields() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeSessionReplayConstants$SemanticsKeys;", "", "()V", "NEW_RELIC_ID", "", "NEW_RELIC_PRIVACY", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class SemanticsKeys {
        public static final int $stable = 0;

        @NotNull
        public static final SemanticsKeys INSTANCE = new SemanticsKeys();

        @NotNull
        public static final String NEW_RELIC_ID = "NewRelicId";

        @NotNull
        public static final String NEW_RELIC_PRIVACY = "NewRelicPrivacy";

        private SemanticsKeys() {
        }
    }

    private ComposeSessionReplayConstants() {
    }
}
