package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"defaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "commonKeyMapping", "shortcutModifier", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "foundation_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    public static final KeyMapping commonKeyMapping(final Function1<? super KeyEvent, Boolean> function1) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt.commonKeyMapping.1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo479mapZmokQxo(android.view.KeyEvent event) {
                if (((Boolean) function1.invoke(KeyEvent.m1794boximpl(event))).booleanValue() && KeyEvent_androidKt.m1810isShiftPressedZmokQxo(event)) {
                    if (Key.m1780equalsimpl0(KeyEvent_androidKt.m1805getKeyZmokQxo(event), MappedKeys.INSTANCE.m522getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) function1.invoke(KeyEvent.m1794boximpl(event))).booleanValue()) {
                    long jM1805getKeyZmokQxo = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m501getCEK5gGoQ()) ? true : Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m511getInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m519getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m520getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m498getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m521getYEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m522getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m1809isCtrlPressedZmokQxo(event)) {
                    return null;
                }
                if (KeyEvent_androidKt.m1810isShiftPressedZmokQxo(event)) {
                    long jM1805getKeyZmokQxo2 = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m506getDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m507getDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m508getDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m505getDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m516getPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m515getPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m513getMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m512getMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m511getInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM1805getKeyZmokQxo3 = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m506getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m507getDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m508getDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m505getDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m516getPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m515getPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m513getMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m512getMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m509getEnterEK5gGoQ()) ? true : Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m514getNumPadEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m500getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m504getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m517getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m503getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m502getCopyEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m518getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }

    static {
        final KeyMapping keyMappingCommonKeyMapping = commonKeyMapping(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            public Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m1809isCtrlPressedZmokQxo(((KeyEvent) obj).getNativeKeyEvent()));
            }
        });
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo479mapZmokQxo(android.view.KeyEvent event) {
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m1810isShiftPressedZmokQxo(event) && KeyEvent_androidKt.m1809isCtrlPressedZmokQxo(event)) {
                    long jM1805getKeyZmokQxo = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m506getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m507getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m508getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo, mappedKeys.m505getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m1809isCtrlPressedZmokQxo(event)) {
                    long jM1805getKeyZmokQxo2 = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m506getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m507getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m508getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m505getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m510getHEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m504getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m500getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo2, mappedKeys2.m499getBackslashEK5gGoQ())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m1810isShiftPressedZmokQxo(event)) {
                    long jM1805getKeyZmokQxo3 = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m513getMoveHomeEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_START;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo3, mappedKeys3.m512getMoveEndEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_END;
                    }
                } else if (KeyEvent_androidKt.m1808isAltPressedZmokQxo(event)) {
                    long jM1805getKeyZmokQxo4 = KeyEvent_androidKt.m1805getKeyZmokQxo(event);
                    MappedKeys mappedKeys4 = MappedKeys.INSTANCE;
                    if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo4, mappedKeys4.m500getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (Key.m1780equalsimpl0(jM1805getKeyZmokQxo4, mappedKeys4.m504getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? keyMappingCommonKeyMapping.mo479mapZmokQxo(event) : keyCommand;
            }
        };
    }
}
