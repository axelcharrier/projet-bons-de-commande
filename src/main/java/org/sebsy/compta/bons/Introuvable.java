package org.sebsy.compta.bons;

class Introuvable extends RuntimeException {
    Introuvable(String quoi, Object id) {
        super(quoi + " " + id + " introuvable");
    }
}
