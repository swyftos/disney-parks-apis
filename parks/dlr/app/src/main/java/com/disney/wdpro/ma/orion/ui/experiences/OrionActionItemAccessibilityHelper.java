package com.disney.wdpro.ma.orion.ui.experiences;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J2\u0010\r\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J>\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J4\u0010\u000f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J4\u0010\u0011\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J>\u0010\u0012\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J>\u0010\u0013\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J4\u0010\u0015\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J>\u0010\u0016\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J>\u0010\u0017\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J2\u0010\u0018\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J>\u0010\u0019\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J2\u0010\u001a\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J>\u0010\u001b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J2\u0010\u001c\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "", "<init>", "()V", "getStandByOfferAvailableAccessibilityText", "", "placeholderCopy", "itemPosition", "", "itemCount", "title", "copy", "ctaCopy", "getStandByOfferUnavailableAccessibilityText", "getVirtualQueueOfferAvailableAccessibilityText", "getVirtualQueueOfferUnvailableAccessibilityText", "unavailableCopy", "getVirtualQueueNextWindowAccessibilityText", "getVirtualQueueOfferBookedAccessibilityText", "getExpeditedAccessAvailableAccessibilityText", "timeCopy", "getExpeditedAccessUnavailableAccessibilityText", "getExpeditedAccessBookedAccessibilityText", "getMobileOrderOfferAvailableAccessibilityText", "getMobileOrderOfferUnavailableAccessibilityText", "getWalkUpOfferAvailableAccessibilityText", "getWalkUpOfferUnavailableAccessibilityText", "getReservationOfferAvailableAccessibilityText", "getReservationOfferUnavailableAccessibilityText", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionActionItemAccessibilityHelper {
    public static final int $stable = 0;

    @Inject
    public OrionActionItemAccessibilityHelper() {
    }

    @NotNull
    public final String getExpeditedAccessAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String timeCopy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", timeCopy == null ? "" : timeCopy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getExpeditedAccessBookedAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String timeCopy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", timeCopy == null ? "" : timeCopy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getExpeditedAccessUnavailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String unavailableCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", unavailableCopy == null ? "" : unavailableCopy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    return strReplace$default4;
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getMobileOrderOfferAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getMobileOrderOfferUnavailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @NotNull String copy) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default4 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default4 != null && (strReplace$default3 = StringsKt.replace$default(strReplace$default4, "{copy}", copy, false, 4, (Object) null)) != null) {
                return strReplace$default3;
            }
        }
        return "";
    }

    @NotNull
    public final String getReservationOfferAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getReservationOfferUnavailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @NotNull String copy) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default4 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default4 != null && (strReplace$default3 = StringsKt.replace$default(strReplace$default4, "{copy}", copy, false, 4, (Object) null)) != null) {
                return strReplace$default3;
            }
        }
        return "";
    }

    @NotNull
    public final String getStandByOfferAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getStandByOfferUnavailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @NotNull String copy) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default4 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default4 != null && (strReplace$default3 = StringsKt.replace$default(strReplace$default4, "{copy}", copy, false, 4, (Object) null)) != null) {
                return strReplace$default3;
            }
        }
        return "";
    }

    @NotNull
    public final String getVirtualQueueNextWindowAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    return strReplace$default4;
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getVirtualQueueOfferAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getVirtualQueueOfferBookedAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getVirtualQueueOfferUnvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String unavailableCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", unavailableCopy == null ? "" : unavailableCopy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    return strReplace$default4;
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getWalkUpOfferAvailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @Nullable String copy, @Nullable String ctaCopy) {
        String strReplace$default;
        String strReplace$default2;
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default3 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default3 != null) {
                String strReplace$default4 = StringsKt.replace$default(strReplace$default3, "{copy}", copy == null ? "" : copy, false, 4, (Object) null);
                if (strReplace$default4 != null) {
                    String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "{ctaCopy}", ctaCopy == null ? "" : ctaCopy, false, 4, (Object) null);
                    if (strReplace$default5 != null) {
                        return strReplace$default5;
                    }
                }
            }
        }
        return "";
    }

    @NotNull
    public final String getWalkUpOfferUnavailableAccessibilityText(@Nullable String placeholderCopy, int itemPosition, int itemCount, @Nullable String title, @NotNull String copy) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (placeholderCopy != null && (strReplace$default = StringsKt.replace$default(placeholderCopy, "{itemPosition}", String.valueOf(itemPosition), false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, "{itemCount}", String.valueOf(itemCount), false, 4, (Object) null)) != null) {
            String strReplace$default4 = StringsKt.replace$default(strReplace$default2, "{title}", title == null ? "" : title, false, 4, (Object) null);
            if (strReplace$default4 != null && (strReplace$default3 = StringsKt.replace$default(strReplace$default4, "{copy}", copy, false, 4, (Object) null)) != null) {
                return strReplace$default3;
            }
        }
        return "";
    }
}
