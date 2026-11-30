package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u65 implements ha {
    public final /* synthetic */ ug5 a;

    public u65(ug5 ug5Var) {
        this.a = ug5Var;
    }

    @Override // com.snap.camerakit.internal.ha
    public final boolean a(y95 y95Var) {
        vc0.j(y95Var, "key");
        sq5.a(y95Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(Boolean.class, y95Var);
        Class cls = Boolean.TYPE;
        if (!(Boolean.class.equals(cls) ? true : Boolean.class.equals(Boolean.class))) {
            if (!(Boolean.class.equals(Integer.class) ? true : Boolean.class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(Boolean.class.equals(cls2) ? true : Boolean.class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(Boolean.class.equals(cls3) ? true : Boolean.class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(Boolean.class.equals(cls4) ? true : Boolean.class.equals(Double.class))) {
                            if (!(Boolean.class.equals(String.class) ? true : Boolean.class.equals(String.class))) {
                                if (!(Boolean.class.equals(byte[].class) ? true : Boolean.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Boolean.class + ']');
                                }
                                if (!vc0.f(y95Var.b().a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(y95Var.b().a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(y95Var.b().a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(y95Var.b().a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(y95Var.b().a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(y95Var.b().a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(y95Var.b().a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, y95Var).B0();
        if (objB0 != null) {
            return ((Boolean) objB0).booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.snap.camerakit.internal.ha
    public final String b(y95 y95Var) {
        sq5.a(y95Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(String.class, y95Var);
        Class cls = Boolean.TYPE;
        if (!(String.class.equals(cls) ? true : String.class.equals(Boolean.class))) {
            if (!(String.class.equals(Integer.class) ? true : String.class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(String.class.equals(cls2) ? true : String.class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(String.class.equals(cls3) ? true : String.class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(String.class.equals(cls4) ? true : String.class.equals(Double.class))) {
                            if (!(String.class.equals(String.class) ? true : String.class.equals(String.class))) {
                                if (!(String.class.equals(byte[].class) ? true : String.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + String.class + ']');
                                }
                                if (!vc0.f(y95Var.b().a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(y95Var.b().a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(y95Var.b().a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(y95Var.b().a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(y95Var.b().a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(y95Var.b().a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(y95Var.b().a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, y95Var).B0();
        if (objB0 != null) {
            return (String) objB0;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    @Override // com.snap.camerakit.internal.ha
    public final float c(j12 j12Var) {
        vc0.j(j12Var, "key");
        sq5.a(j12Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(Float.class, j12Var);
        Class cls = Boolean.TYPE;
        if (!(Float.class.equals(cls) ? true : Float.class.equals(Boolean.class))) {
            if (!(Float.class.equals(Integer.class) ? true : Float.class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(Float.class.equals(cls2) ? true : Float.class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(Float.class.equals(cls3) ? true : Float.class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(Float.class.equals(cls4) ? true : Float.class.equals(Double.class))) {
                            if (!(Float.class.equals(String.class) ? true : Float.class.equals(String.class))) {
                                if (!(Float.class.equals(byte[].class) ? true : Float.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Float.class + ']');
                                }
                                if (!vc0.f(j12Var.b.a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(j12Var.b.a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(j12Var.b.a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(j12Var.b.a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(j12Var.b.a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(j12Var.b.a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(j12Var.b.a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, j12Var).B0();
        if (objB0 != null) {
            return ((Float) objB0).floatValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }

    @Override // com.snap.camerakit.internal.ha
    public final int d(j12 j12Var) {
        sq5.a(j12Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(Integer.class, j12Var);
        Class cls = Boolean.TYPE;
        if (!(Integer.class.equals(cls) ? true : Integer.class.equals(Boolean.class))) {
            if (!(Integer.class.equals(Integer.class) ? true : Integer.class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(Integer.class.equals(cls2) ? true : Integer.class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(Integer.class.equals(cls3) ? true : Integer.class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(Integer.class.equals(cls4) ? true : Integer.class.equals(Double.class))) {
                            if (!(Integer.class.equals(String.class) ? true : Integer.class.equals(String.class))) {
                                if (!(Integer.class.equals(byte[].class) ? true : Integer.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Integer.class + ']');
                                }
                                if (!vc0.f(j12Var.b.a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(j12Var.b.a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(j12Var.b.a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(j12Var.b.a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(j12Var.b.a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(j12Var.b.a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(j12Var.b.a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, j12Var).B0();
        if (objB0 != null) {
            return ((Integer) objB0).intValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    @Override // com.snap.camerakit.internal.ha
    public final byte[] e(j12 j12Var) {
        sq5.a(j12Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(byte[].class, j12Var);
        Class cls = Boolean.TYPE;
        if (!(byte[].class.equals(cls) ? true : byte[].class.equals(Boolean.class))) {
            if (!(byte[].class.equals(Integer.class) ? true : byte[].class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(byte[].class.equals(cls2) ? true : byte[].class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(byte[].class.equals(cls3) ? true : byte[].class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(byte[].class.equals(cls4) ? true : byte[].class.equals(Double.class))) {
                            if (!(byte[].class.equals(String.class) ? true : byte[].class.equals(String.class))) {
                                if (!(byte[].class.equals(byte[].class) ? true : byte[].class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + byte[].class + ']');
                                }
                                if (!vc0.f(j12Var.b.a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(j12Var.b.a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(j12Var.b.a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(j12Var.b.a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(j12Var.b.a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(j12Var.b.a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(j12Var.b.a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, j12Var).B0();
        if (objB0 != null) {
            return (byte[]) objB0;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
    }

    @Override // com.snap.camerakit.internal.ha
    public final long f(j12 j12Var) {
        sq5.a(j12Var);
        ug5 ug5Var = this.a;
        wm4 wm4Var = new wm4(Long.class, j12Var);
        Class cls = Boolean.TYPE;
        if (!(Long.class.equals(cls) ? true : Long.class.equals(Boolean.class))) {
            if (!(Long.class.equals(Integer.class) ? true : Long.class.equals(Integer.class))) {
                Class cls2 = Long.TYPE;
                if (!(Long.class.equals(cls2) ? true : Long.class.equals(Long.class))) {
                    Class cls3 = Float.TYPE;
                    if (!(Long.class.equals(cls3) ? true : Long.class.equals(Float.class))) {
                        Class cls4 = Double.TYPE;
                        if (!(Long.class.equals(cls4) ? true : Long.class.equals(Double.class))) {
                            if (!(Long.class.equals(String.class) ? true : Long.class.equals(String.class))) {
                                if (!(Long.class.equals(byte[].class) ? true : Long.class.equals(Byte[].class))) {
                                    throw new IllegalArgumentException("Unsupported input type: [" + Long.class + ']');
                                }
                                if (!vc0.f(j12Var.b.a, byte[].class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(j12Var.b.a, String.class)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(j12Var.b.a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(j12Var.b.a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(j12Var.b.a, cls2)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(j12Var.b.a, Integer.TYPE)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
        } else if (!vc0.f(j12Var.b.a, cls)) {
            throw new IllegalArgumentException(wm4Var.a().toString());
        }
        Object objB0 = ug5.b(ug5Var, j12Var).B0();
        if (objB0 != null) {
            return ((Long) objB0).longValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }
}
