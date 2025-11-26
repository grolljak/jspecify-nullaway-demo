package org.example

class Dog {

    fun bark(shouldBark: Boolean): String? {
        return if (shouldBark) {
            "bark"
        } else {
            null
        }
    }
}