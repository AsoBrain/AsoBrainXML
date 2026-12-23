/*
 * AsoBrain XML Library
 * Copyright (C) 2026 Peter S. Heijnen
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 */
package ab.xml;

import java.util.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests that {@link XMLReaderFactory} and {@link XMLWriterFactory} can create
 * their implementations.
 */
class TestXMLFactories
{
	private static List<String> readerFactories()
	{
		return List.of( XMLReaderFactory.FACTORY_CLASS_NAMES );
	}

	private static List<String> writerFactories()
	{
		return List.of( XMLWriterFactory.FACTORY_CLASS_NAMES );
	}

	@Test
	void newReaderFactory()
	{
		assertInstanceOf( XmlPullReaderFactory.class, XMLReaderFactory.newInstance() );
	}

	@Test
	void newWriterFactory()
	{
		assertInstanceOf( XmlPullWriterFactory.class, XMLWriterFactory.newInstance() );
	}

	@ParameterizedTest
	@MethodSource( "readerFactories" )
	void createReaderFactory( String className )
	{
		assertNotNull( XMLReaderFactory.newFactory( className ) );
	}

	@ParameterizedTest
	@MethodSource( "writerFactories" )
	void createWriterFactory( String className )
	{
		assertNotNull( XMLWriterFactory.newFactory( className ) );
	}
}
