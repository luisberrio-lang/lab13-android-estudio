package com.gdg.pomodorotec.data

import com.gdg.pomodorotec.model.ClothingItem
import com.gdg.pomodorotec.model.Store

object RopaCheckDataSource {
    val categories = listOf("Polos", "Casacas", "Jeans", "Zapatillas", "Camisas")

    val products = listOf(
        ClothingItem(1, "Polo algodón básico", "Polos", "Saga Falabella", "Grande", 39.90, "Lima", "Polo urbano de algodón para uso diario.", "local://saga/polo-basico"),
        ClothingItem(2, "Polo estampado juvenil", "Polos", "Topitop", "Grande", 29.90, "Lima", "Polo ligero con estampado casual.", "local://topitop/polo-estampado"),
        ClothingItem(3, "Polo oversize Gamarra", "Polos", "Gamarra", "Pequeña", 24.50, "La Victoria, Lima", "Polo oversize de tienda local con colores variados.", "local://gamarra/polo-oversize"),
        ClothingItem(4, "Casaca denim", "Casacas", "Ripley", "Grande", 149.90, "Lima", "Casaca denim clásica para media estación.", "local://ripley/casaca-denim"),
        ClothingItem(5, "Casaca acolchada", "Casacas", "Oechsle", "Grande", 129.90, "Lima", "Casaca abrigadora con cierre frontal.", "local://oechsle/casaca-acolchada"),
        ClothingItem(6, "Casaca bomber local", "Casacas", "Tienda Local Arequipa", "Pequeña", 99.90, "Arequipa", "Casaca bomber de confección local.", "local://arequipa/casaca-bomber"),
        ClothingItem(7, "Jean skinny azul", "Jeans", "Saga Falabella", "Grande", 119.90, "Lima", "Jean stretch de corte skinny.", "local://saga/jean-skinny"),
        ClothingItem(8, "Jean recto clásico", "Jeans", "Topitop", "Grande", 89.90, "Lima", "Jean recto resistente para uso diario.", "local://topitop/jean-recto"),
        ClothingItem(9, "Jean Gamarra azul", "Jeans", "Gamarra", "Pequeña", 69.90, "La Victoria, Lima", "Jean de tienda pequeña con acabado azul medio.", "local://gamarra/jean-azul"),
        ClothingItem(10, "Zapatillas urbanas", "Zapatillas", "Platanitos", "Grande", 159.90, "Lima", "Zapatillas cómodas para caminar.", "local://platanitos/zapatillas-urbanas"),
        ClothingItem(11, "Zapatillas running", "Zapatillas", "Ripley", "Grande", 189.90, "Lima", "Zapatillas deportivas con suela flexible.", "local://ripley/zapatillas-running"),
        ClothingItem(12, "Zapatillas lona local", "Zapatillas", "Gamarra", "Pequeña", 79.90, "La Victoria, Lima", "Zapatillas de lona de producción local.", "local://gamarra/zapatillas-lona"),
        ClothingItem(13, "Camisa manga larga", "Camisas", "Oechsle", "Grande", 89.90, "Lima", "Camisa formal de manga larga.", "local://oechsle/camisa-larga"),
        ClothingItem(14, "Camisa casual cuadros", "Camisas", "Topitop", "Grande", 69.90, "Lima", "Camisa casual a cuadros para salidas.", "local://topitop/camisa-cuadros"),
        ClothingItem(15, "Camisa lino local", "Camisas", "Tienda Local Arequipa", "Pequeña", 59.90, "Arequipa", "Camisa fresca de lino en tienda independiente.", "local://arequipa/camisa-lino")
    )

    val stores = listOf(
        Store(1, "Saga Falabella", "Grande", "Lima y provincias", products.count { it.storeName == "Saga Falabella" }),
        Store(2, "Ripley", "Grande", "Lima y provincias", products.count { it.storeName == "Ripley" }),
        Store(3, "Oechsle", "Grande", "Lima y provincias", products.count { it.storeName == "Oechsle" }),
        Store(4, "Platanitos", "Grande", "Lima", products.count { it.storeName == "Platanitos" }),
        Store(5, "Topitop", "Grande", "Lima y provincias", products.count { it.storeName == "Topitop" }),
        Store(6, "Gamarra", "Pequeña", "La Victoria, Lima", products.count { it.storeName == "Gamarra" }),
        Store(7, "Tienda Local Arequipa", "Pequeña", "Arequipa", products.count { it.storeName == "Tienda Local Arequipa" })
    )
}
