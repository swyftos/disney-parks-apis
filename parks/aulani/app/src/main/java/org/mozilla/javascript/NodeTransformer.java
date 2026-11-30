package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.Symbol;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class NodeTransformer {
    private boolean hasFinally;
    private ObjArray loopEnds;
    private ObjArray loops;

    protected void visitCall(Node node, ScriptNode scriptNode) {
    }

    protected void visitNew(Node node, ScriptNode scriptNode) {
    }

    public final void transform(ScriptNode scriptNode) {
        transformCompilationUnit(scriptNode);
        for (int i = 0; i != scriptNode.getFunctionCount(); i++) {
            transform(scriptNode.getFunctionNode(i));
        }
    }

    private void transformCompilationUnit(ScriptNode scriptNode) {
        this.loops = new ObjArray();
        this.loopEnds = new ObjArray();
        this.hasFinally = false;
        boolean z = scriptNode.getType() != 109 || ((FunctionNode) scriptNode).requiresActivation();
        scriptNode.flattenSymbolTable(!z);
        transformCompilationUnit_r(scriptNode, scriptNode, scriptNode, z, (scriptNode instanceof AstRoot) && ((AstRoot) scriptNode).isInStrictMode());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:148:0x0279  */
    /* JADX WARN: Code duplicated, block: B:150:0x0280 A[LOOP:4: B:150:0x0280->B:152:0x0288, LOOP_START, PHI: r4
  0x0280: PHI (r4v9 org.mozilla.javascript.Node) = (r4v7 org.mozilla.javascript.Node), (r4v12 org.mozilla.javascript.Node) binds: [B:149:0x027e, B:152:0x0288] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x0288 A[LOOP:4: B:150:0x0280->B:152:0x0288, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x029d  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:204:0x0379  */
    /* JADX WARN: Code duplicated, block: B:211:0x0397  */
    /* JADX WARN: Code duplicated, block: B:212:0x039b  */
    /* JADX WARN: Code duplicated, block: B:217:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0146  */
    /* JADX WARN: Code duplicated, block: B:84:0x015b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0162  */
    /* JADX WARN: Code duplicated, block: B:88:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:0x0180  */
    /* JADX WARN: Code duplicated, block: B:95:0x0190  */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x019a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.mozilla.javascript.NodeTransformer] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.mozilla.javascript.Node] */
    /* JADX WARN: Type inference failed for: r4v25, types: [org.mozilla.javascript.Node] */
    /* JADX WARN: Type inference failed for: r4v30, types: [org.mozilla.javascript.Node] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [org.mozilla.javascript.Node] */
    /* JADX WARN: Type inference failed for: r4v35 */
    private void transformCompilationUnit_r(ScriptNode scriptNode, Node node, Scope scope, boolean z, boolean z2) {
        ?? AddBeforeCurrent;
        Scope scope2;
        int i;
        Node node2;
        Node node3;
        Jump jump;
        Node firstChild;
        Node firstChild2;
        Node lastChild;
        Node firstChild3;
        Scope definingScope;
        boolean z3;
        Node node4;
        Node firstChild4;
        int i2;
        ?? r0 = this;
        scriptNode = scriptNode;
        scope = scope;
        Map<String, Symbol> map = null;
        Node next = null;
        while (true) {
            if (next == null) {
                next = node.getFirstChild();
                AddBeforeCurrent = map;
            } else {
                AddBeforeCurrent = next;
                next = next.getNext();
            }
            if (next == null) {
                return;
            }
            int type = next.getType();
            if (z && ((type == 129 || type == 132 || type == 157) && (next instanceof Scope))) {
                Scope scope3 = (Scope) next;
                if (scope3.getSymbolTable() != null) {
                    Node node5 = new Node(type == 157 ? 158 : 153);
                    Node node6 = new Node(153);
                    node5.addChildToBack(node6);
                    Iterator<String> it = scope3.getSymbolTable().keySet().iterator();
                    while (it.hasNext()) {
                        node6.addChildToBack(Node.newString(39, it.next()));
                    }
                    scope3.setSymbolTable(map);
                    Node nodeReplaceCurrent = replaceCurrent(node, AddBeforeCurrent, next, node5);
                    int type2 = nodeReplaceCurrent.getType();
                    node5.addChildToBack(next);
                    next = nodeReplaceCurrent;
                    type = type2;
                }
            }
            if (type == 3) {
                if (!r0.loopEnds.isEmpty()) {
                    r0.loopEnds.pop();
                    r0.loops.pop();
                }
                if (next instanceof Scope) {
                    scope2 = (Scope) next;
                } else {
                    scope2 = scope;
                }
                r0.transformCompilationUnit_r(scriptNode, next, scope2, z, z2);
                r0 = this;
            } else {
                boolean z4 = false;
                if (type == 4) {
                    if (scriptNode.getType() == 109 && ((FunctionNode) scriptNode).isGenerator()) {
                        z4 = true;
                    }
                    if (z4) {
                        i = 1;
                        next.putIntProp(20, 1);
                    } else {
                        i = 1;
                    }
                    if (r0.hasFinally) {
                        int size = r0.loops.size() - i;
                        Node node7 = null;
                        while (size >= 0) {
                            Node node8 = (Node) r0.loops.get(size);
                            int type3 = node8.getType();
                            if (type3 == 81 || type3 == 123) {
                                if (type3 == 81) {
                                    jump = new Jump(135);
                                    jump.target = ((Jump) node8).getFinally();
                                } else {
                                    node2 = new Node(3);
                                }
                                if (node7 == null) {
                                    node3 = node2;
                                    node3 = jump;
                                    node7 = new Node(129, next.getLineno());
                                } else {
                                    node3 = node2;
                                    node3 = jump;
                                    node7 = node7;
                                }
                                node7.addChildToBack(node3);
                            }
                            size--;
                            node7 = node7;
                        }
                        if (node7 != null) {
                            Node firstChild5 = next.getFirstChild();
                            Node nodeReplaceCurrent2 = replaceCurrent(node, AddBeforeCurrent, next, node7);
                            if (firstChild5 == null || z4) {
                                node7.addChildToBack(next);
                            } else {
                                Node node9 = new Node(134, firstChild5);
                                node7.addChildToFront(node9);
                                node7.addChildToBack(new Node(64));
                                r0.transformCompilationUnit_r(scriptNode, node9, scope, z, z2);
                            }
                            next = nodeReplaceCurrent2;
                        }
                    }
                } else if (type == 7) {
                    firstChild = next.getFirstChild();
                    if (type == 7) {
                        while (firstChild.getType() == 26) {
                            firstChild = firstChild.getFirstChild();
                        }
                        if (firstChild.getType() != 12 || firstChild.getType() == 13) {
                            firstChild2 = firstChild.getFirstChild();
                            lastChild = firstChild.getLastChild();
                            if (firstChild2.getType() != 39 && firstChild2.getString().equals("undefined")) {
                                firstChild = lastChild;
                            } else if (lastChild.getType() == 39 && lastChild.getString().equals("undefined")) {
                                firstChild = firstChild2;
                            }
                        }
                    }
                    if (firstChild.getType() == 33) {
                        firstChild.setType(34);
                    }
                } else {
                    if (type != 8) {
                        if (type == 38) {
                            r0.visitCall(next, scriptNode);
                        } else if (type != 39) {
                            if (type == 72) {
                                ((FunctionNode) scriptNode).addResumptionPoint(next);
                            } else if (type == 81) {
                                Node node10 = ((Jump) next).getFinally();
                                if (node10 != null) {
                                    r0.hasFinally = true;
                                    r0.loops.push(next);
                                    r0.loopEnds.push(node10);
                                }
                            } else if (type == 114) {
                                r0.loops.push(next);
                                r0.loopEnds.push(((Jump) next).target);
                            } else if (type == 137) {
                                Scope definingScope2 = scope.getDefiningScope(next.getString());
                                if (definingScope2 != null) {
                                    next.setScope(definingScope2);
                                }
                            } else if (type != 158) {
                                switch (type) {
                                    case 30:
                                        r0.visitNew(next, scriptNode);
                                        break;
                                    case 31:
                                        break;
                                    case 32:
                                        firstChild = next.getFirstChild();
                                        if (type == 7) {
                                            while (firstChild.getType() == 26) {
                                                firstChild = firstChild.getFirstChild();
                                            }
                                            if (firstChild.getType() != 12) {
                                                firstChild2 = firstChild.getFirstChild();
                                                lastChild = firstChild.getLastChild();
                                                if (firstChild2.getType() != 39) {
                                                    if (lastChild.getType() == 39) {
                                                        firstChild = firstChild2;
                                                    }
                                                } else if (lastChild.getType() == 39) {
                                                    firstChild = firstChild2;
                                                }
                                            } else {
                                                firstChild2 = firstChild.getFirstChild();
                                                lastChild = firstChild.getLastChild();
                                                if (firstChild2.getType() != 39) {
                                                    if (lastChild.getType() == 39) {
                                                        firstChild = firstChild2;
                                                    }
                                                } else if (lastChild.getType() == 39) {
                                                    firstChild = firstChild2;
                                                }
                                            }
                                        }
                                        if (firstChild.getType() == 33) {
                                            firstChild.setType(34);
                                        }
                                        break;
                                    default:
                                        switch (type) {
                                            case 120:
                                            case 121:
                                                Jump jump2 = (Jump) next;
                                                Jump jumpStatement = jump2.getJumpStatement();
                                                if (jumpStatement == null) {
                                                    Kit.codeBug();
                                                }
                                                int size2 = r0.loops.size();
                                                while (true) {
                                                    if (size2 == 0) {
                                                        throw Kit.codeBug();
                                                    }
                                                    size2--;
                                                    Node node11 = (Node) r0.loops.get(size2);
                                                    if (node11 != jumpStatement) {
                                                        int type4 = node11.getType();
                                                        if (type4 == 123) {
                                                            AddBeforeCurrent = addBeforeCurrent(node, AddBeforeCurrent, next, new Node(3));
                                                        } else if (type4 == 81) {
                                                            Jump jump3 = new Jump(135);
                                                            jump3.target = ((Jump) node11).getFinally();
                                                            AddBeforeCurrent = addBeforeCurrent(node, AddBeforeCurrent, next, jump3);
                                                        }
                                                    } else {
                                                        if (type == 120) {
                                                            jump2.target = jumpStatement.target;
                                                        } else {
                                                            jump2.target = jumpStatement.getContinue();
                                                        }
                                                        jump2.setType(5);
                                                        break;
                                                    }
                                                }
                                                break;
                                            case 122:
                                                node4 = new Node(129);
                                                firstChild4 = next.getFirstChild();
                                                while (firstChild4 != null) {
                                                    Node next2 = firstChild4.getNext();
                                                    if (firstChild4.getType() == 39) {
                                                        if (!firstChild4.hasChildren()) {
                                                            Node firstChild6 = firstChild4.getFirstChild();
                                                            firstChild4.removeChild(firstChild6);
                                                            firstChild4.setType(49);
                                                            if (type == 154) {
                                                                i2 = 155;
                                                            } else {
                                                                i2 = 8;
                                                            }
                                                            firstChild4 = new Node(i2, firstChild4, firstChild6);
                                                        }
                                                        firstChild4 = next2;
                                                    } else if (firstChild4.getType() != 158) {
                                                        throw Kit.codeBug();
                                                    }
                                                    node4.addChildToBack(new Node(133, firstChild4, next.getLineno()));
                                                    firstChild4 = next2;
                                                }
                                                next = replaceCurrent(node, AddBeforeCurrent, next, node4);
                                                break;
                                            case 123:
                                                r0.loops.push(next);
                                                Node next3 = next.getNext();
                                                if (next3.getType() != 3) {
                                                    Kit.codeBug();
                                                }
                                                r0.loopEnds.push(next3);
                                                break;
                                            default:
                                                switch (type) {
                                                    case 130:
                                                    case 132:
                                                        r0.loops.push(next);
                                                        r0.loopEnds.push(((Jump) next).target);
                                                        break;
                                                    case 131:
                                                        if (!r0.loopEnds.isEmpty() && r0.loopEnds.peek() == next) {
                                                            r0.loopEnds.pop();
                                                            r0.loops.pop();
                                                        }
                                                        break;
                                                    default:
                                                        switch (type) {
                                                            case 153:
                                                                if (next.getFirstChild().getType() == 153) {
                                                                    if (scriptNode.getType() == 109 || ((FunctionNode) scriptNode).requiresActivation()) {
                                                                        z3 = true;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    next = r0.visitLet(z3, node, AddBeforeCurrent, next);
                                                                } else {
                                                                    node4 = new Node(129);
                                                                    firstChild4 = next.getFirstChild();
                                                                    while (firstChild4 != null) {
                                                                        Node next4 = firstChild4.getNext();
                                                                        if (firstChild4.getType() == 39) {
                                                                            if (!firstChild4.hasChildren()) {
                                                                                Node firstChild7 = firstChild4.getFirstChild();
                                                                                firstChild4.removeChild(firstChild7);
                                                                                firstChild4.setType(49);
                                                                                if (type == 154) {
                                                                                    i2 = 155;
                                                                                } else {
                                                                                    i2 = 8;
                                                                                }
                                                                                firstChild4 = new Node(i2, firstChild4, firstChild7);
                                                                            }
                                                                            firstChild4 = next4;
                                                                        } else if (firstChild4.getType() != 158) {
                                                                            throw Kit.codeBug();
                                                                        }
                                                                        node4.addChildToBack(new Node(133, firstChild4, next.getLineno()));
                                                                        firstChild4 = next4;
                                                                    }
                                                                    next = replaceCurrent(node, AddBeforeCurrent, next, node4);
                                                                }
                                                                break;
                                                            case 154:
                                                                node4 = new Node(129);
                                                                firstChild4 = next.getFirstChild();
                                                                while (firstChild4 != null) {
                                                                    Node next5 = firstChild4.getNext();
                                                                    if (firstChild4.getType() == 39) {
                                                                        if (!firstChild4.hasChildren()) {
                                                                            Node firstChild8 = firstChild4.getFirstChild();
                                                                            firstChild4.removeChild(firstChild8);
                                                                            firstChild4.setType(49);
                                                                            if (type == 154) {
                                                                                i2 = 155;
                                                                            } else {
                                                                                i2 = 8;
                                                                            }
                                                                            firstChild4 = new Node(i2, firstChild4, firstChild8);
                                                                        }
                                                                        firstChild4 = next5;
                                                                    } else if (firstChild4.getType() != 158) {
                                                                        throw Kit.codeBug();
                                                                    }
                                                                    node4.addChildToBack(new Node(133, firstChild4, next.getLineno()));
                                                                    firstChild4 = next5;
                                                                }
                                                                next = replaceCurrent(node, AddBeforeCurrent, next, node4);
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else if (next.getFirstChild().getType() == 153) {
                                if (scriptNode.getType() == 109) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                next = r0.visitLet(z3, node, AddBeforeCurrent, next);
                            } else {
                                node4 = new Node(129);
                                firstChild4 = next.getFirstChild();
                                while (firstChild4 != null) {
                                    Node next6 = firstChild4.getNext();
                                    if (firstChild4.getType() == 39) {
                                        if (!firstChild4.hasChildren()) {
                                            Node firstChild9 = firstChild4.getFirstChild();
                                            firstChild4.removeChild(firstChild9);
                                            firstChild4.setType(49);
                                            if (type == 154) {
                                                i2 = 155;
                                            } else {
                                                i2 = 8;
                                            }
                                            firstChild4 = new Node(i2, firstChild4, firstChild9);
                                        }
                                        firstChild4 = next6;
                                    } else if (firstChild4.getType() != 158) {
                                        throw Kit.codeBug();
                                    }
                                    node4.addChildToBack(new Node(133, firstChild4, next.getLineno()));
                                    firstChild4 = next6;
                                }
                                next = replaceCurrent(node, AddBeforeCurrent, next, node4);
                            }
                        }
                    } else if (z2) {
                        next.setType(73);
                    }
                    if (!z) {
                        if (type == 39) {
                            firstChild3 = next;
                        } else {
                            firstChild3 = next.getFirstChild();
                            if (firstChild3.getType() != 49) {
                                if (type != 31) {
                                    throw Kit.codeBug();
                                }
                            }
                        }
                        if (firstChild3.getScope() == null && (definingScope = scope.getDefiningScope(firstChild3.getString())) != null) {
                            firstChild3.setScope(definingScope);
                            if (type == 39) {
                                next.setType(55);
                            } else if (type == 8 || type == 73) {
                                next.setType(56);
                                firstChild3.setType(41);
                            } else if (type == 155) {
                                next.setType(156);
                                firstChild3.setType(41);
                            } else if (type == 31) {
                                next = replaceCurrent(node, AddBeforeCurrent, next, new Node(44));
                            } else {
                                throw Kit.codeBug();
                            }
                        }
                    }
                }
                if (next instanceof Scope) {
                    scope2 = (Scope) next;
                } else {
                    scope2 = scope;
                }
                r0.transformCompilationUnit_r(scriptNode, next, scope2, z, z2);
                r0 = this;
            }
            map = null;
            r0 = r0;
        }
    }

    protected Node visitLet(boolean z, Node node, Node node2, Node node3) {
        Node node4;
        Node firstChild;
        Node node5;
        Node firstChild2;
        Node firstChild3 = node3.getFirstChild();
        Node next = firstChild3.getNext();
        node3.removeChild(firstChild3);
        node3.removeChild(next);
        int i = 158;
        boolean z2 = node3.getType() == 158;
        int i2 = 153;
        if (z) {
            Node nodeReplaceCurrent = replaceCurrent(node, node2, node3, new Node(z2 ? 159 : 129));
            ArrayList arrayList = new ArrayList();
            Node node6 = new Node(66);
            Node firstChild4 = firstChild3.getFirstChild();
            while (firstChild4 != null) {
                if (firstChild4.getType() == i) {
                    List list = (List) firstChild4.getProp(22);
                    Node firstChild5 = firstChild4.getFirstChild();
                    if (firstChild5.getType() != i2) {
                        throw Kit.codeBug();
                    }
                    if (z2) {
                        node5 = new Node(89, firstChild5.getNext(), next);
                    } else {
                        node5 = new Node(129, new Node(133, firstChild5.getNext()), next);
                    }
                    if (list != null) {
                        arrayList.addAll(list);
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            node6.addChildToBack(new Node(126, Node.newNumber(0.0d)));
                        }
                    }
                    firstChild2 = firstChild5.getFirstChild();
                } else {
                    node5 = next;
                    firstChild2 = firstChild4;
                }
                if (firstChild2.getType() != 39) {
                    throw Kit.codeBug();
                }
                arrayList.add(ScriptRuntime.getIndexObject(firstChild2.getString()));
                Node firstChild6 = firstChild2.getFirstChild();
                if (firstChild6 == null) {
                    firstChild6 = new Node(126, Node.newNumber(0.0d));
                }
                node6.addChildToBack(firstChild6);
                firstChild4 = firstChild4.getNext();
                next = node5;
                i = 158;
                i2 = 153;
            }
            node6.putProp(12, arrayList.toArray());
            nodeReplaceCurrent.addChildToBack(new Node(2, node6));
            nodeReplaceCurrent.addChildToBack(new Node(123, next));
            nodeReplaceCurrent.addChildToBack(new Node(3));
            return nodeReplaceCurrent;
        }
        Node nodeReplaceCurrent2 = replaceCurrent(node, node2, node3, new Node(z2 ? 89 : 129));
        Node node7 = new Node(89);
        Node firstChild7 = firstChild3.getFirstChild();
        while (firstChild7 != null) {
            if (firstChild7.getType() == 158) {
                Node firstChild8 = firstChild7.getFirstChild();
                if (firstChild8.getType() != 153) {
                    throw Kit.codeBug();
                }
                if (z2) {
                    node4 = new Node(89, firstChild8.getNext(), next);
                } else {
                    node4 = new Node(129, new Node(133, firstChild8.getNext()), next);
                }
                Scope.joinScopes((Scope) firstChild7, (Scope) node3);
                firstChild = firstChild8.getFirstChild();
            } else {
                node4 = next;
                firstChild = firstChild7;
            }
            if (firstChild.getType() != 39) {
                throw Kit.codeBug();
            }
            Node nodeNewString = Node.newString(firstChild.getString());
            nodeNewString.setScope((Scope) node3);
            Node firstChild9 = firstChild.getFirstChild();
            if (firstChild9 == null) {
                firstChild9 = new Node(126, Node.newNumber(0.0d));
            }
            node7.addChildToBack(new Node(56, nodeNewString, firstChild9));
            firstChild7 = firstChild7.getNext();
            next = node4;
        }
        if (z2) {
            nodeReplaceCurrent2.addChildToBack(node7);
            node3.setType(89);
            nodeReplaceCurrent2.addChildToBack(node3);
            node3.addChildToBack(next);
            if (next instanceof Scope) {
                Scope scope = (Scope) next;
                Scope parentScope = scope.getParentScope();
                Scope scope2 = (Scope) node3;
                scope.setParentScope(scope2);
                scope2.setParentScope(parentScope);
                return nodeReplaceCurrent2;
            }
        } else {
            nodeReplaceCurrent2.addChildToBack(new Node(133, node7));
            node3.setType(129);
            nodeReplaceCurrent2.addChildToBack(node3);
            node3.addChildrenToBack(next);
            if (next instanceof Scope) {
                Scope scope3 = (Scope) next;
                Scope parentScope2 = scope3.getParentScope();
                Scope scope4 = (Scope) node3;
                scope3.setParentScope(scope4);
                scope4.setParentScope(parentScope2);
            }
        }
        return nodeReplaceCurrent2;
    }

    private static Node addBeforeCurrent(Node node, Node node2, Node node3, Node node4) {
        if (node2 == null) {
            if (node3 != node.getFirstChild()) {
                Kit.codeBug();
            }
            node.addChildToFront(node4);
            return node4;
        }
        if (node3 != node2.getNext()) {
            Kit.codeBug();
        }
        node.addChildAfter(node4, node2);
        return node4;
    }

    private static Node replaceCurrent(Node node, Node node2, Node node3, Node node4) {
        if (node2 == null) {
            if (node3 != node.getFirstChild()) {
                Kit.codeBug();
            }
            node.replaceChild(node3, node4);
            return node4;
        }
        if (node2.next == node3) {
            node.replaceChildAfter(node2, node4);
            return node4;
        }
        node.replaceChild(node3, node4);
        return node4;
    }
}
